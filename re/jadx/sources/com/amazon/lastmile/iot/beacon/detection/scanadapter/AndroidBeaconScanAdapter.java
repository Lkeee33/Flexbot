package com.amazon.lastmile.iot.beacon.detection.scanadapter;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pair;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconSignalData;
import com.amazon.lastmile.iot.beacon.detection.info.BeaconId;
import com.amazon.lastmile.iot.beacon.detection.info.BeaconInfo;
import com.amazon.lastmile.iot.beacon.detection.logging.BLog;
import com.amazon.rabbit.platform.location.integrity.SpoofingDetectorConfig;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes25.dex */
public class AndroidBeaconScanAdapter extends BeaconScanAdapter {
    private static final int BLE_RESTART_INTERVAL_IN_MS = 1200000;
    private static final int SCAN_TIME_DIFF_INTERVAL_IN_MS = 1000;
    private static final String TAG = "AndroidBeaconScanAd";
    private Handler mBleRestartHandler;
    private BluetoothAdapter mBluetoothAdapter;
    private Context mContext;
    private ScanCallback mScanCallback;
    private List<ScanFilter> mScanFilterList;
    private ScanSettings mScanSettings;
    private Runnable mBleRestartRunnable = new Runnable() { // from class: com.amazon.lastmile.iot.beacon.detection.scanadapter.AndroidBeaconScanAdapter.2
        @Override // java.lang.Runnable
        public void run() {
            AndroidBeaconScanAdapter.this.restartBleScan();
        }
    };
    private HashSet<BeaconInfo> mBeaconSet = new HashSet<>();

    public AndroidBeaconScanAdapter(List<BeaconInfo> list, Context context) {
        Iterator<BeaconInfo> it = list.iterator();
        while (it.hasNext()) {
            this.mBeaconSet.add(it.next());
        }
        this.mBleRestartHandler = new Handler(context.getMainLooper());
        this.mContext = context;
    }

    private String bytesToHex(byte[] bArr) {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b2 = bArr[i2];
            int i3 = i2 * 2;
            cArr[i3] = charArray[(b2 & 255) >>> 4];
            cArr[i3 + 1] = charArray[b2 & 15];
        }
        return new String(cArr);
    }

    private BeaconId getBeaconInfo(byte[] bArr) {
        for (int i2 = 2; i2 <= 5; i2++) {
            if ((bArr[i2 + 2] & 255) == 2 && (bArr[i2 + 3] & 255) == 21) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(bArr, i2 + 4, bArr2, 0, 16);
                String strBytesToHex = bytesToHex(bArr2);
                return new BeaconId(strBytesToHex.substring(0, 8) + "-" + strBytesToHex.substring(8, 12) + "-" + strBytesToHex.substring(12, 16) + "-" + strBytesToHex.substring(16, 20) + "-" + strBytesToHex.substring(20, 32), ((bArr[i2 + 20] & 255) << 8) | (bArr[i2 + 21] & 255), (bArr[i2 + 23] & 255) | ((bArr[i2 + 22] & 255) << 8));
            }
        }
        return null;
    }

    private boolean isBluetoothBleSupported() {
        return this.mContext.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveBeaconRecord(byte[] bArr, int i2, Long l2) {
        BeaconId beaconInfo = getBeaconInfo(bArr);
        if (beaconInfo != null) {
            BeaconInfo beaconInfo2 = new BeaconInfo(beaconInfo, null, null);
            if (this.mBeaconSet.contains(beaconInfo2)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (l2 != null) {
                    jCurrentTimeMillis = l2.longValue();
                }
                BeaconSignalData beaconSignalData = new BeaconSignalData(jCurrentTimeMillis, i2);
                if (getScanListener() != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Pair(beaconInfo2, beaconSignalData));
                    getScanListener().onScan(arrayList);
                }
            }
        }
    }

    private boolean startBleScan() {
        this.mScanFilterList = new ArrayList();
        ScanSettings.Builder builder = new ScanSettings.Builder();
        builder.setScanMode(2);
        this.mScanSettings = builder.build();
        this.mScanCallback = new ScanCallback() { // from class: com.amazon.lastmile.iot.beacon.detection.scanadapter.AndroidBeaconScanAdapter.1
            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i2) {
                BLog.e(AndroidBeaconScanAdapter.TAG, "Failed to start ble scan.  ErrorCode = " + i2);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i2, ScanResult scanResult) {
                Long lValueOf;
                long timestampNanos = scanResult.getTimestampNanos();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (timestampNanos != 0) {
                    try {
                        lValueOf = Long.valueOf((jCurrentTimeMillis - SystemClock.elapsedRealtime()) + (timestampNanos / 1000000));
                    } catch (UnsatisfiedLinkError e2) {
                        BLog.e(AndroidBeaconScanAdapter.TAG, "System Clock is not supported, e=" + e2);
                        lValueOf = null;
                    }
                } else {
                    lValueOf = null;
                }
                if (lValueOf != null && Math.abs(lValueOf.longValue() - jCurrentTimeMillis) > 1000) {
                    BLog.e(AndroidBeaconScanAdapter.TAG, "Scan record time is very different from current time.  Scan record time = " + lValueOf + " Current time = " + jCurrentTimeMillis);
                }
                AndroidBeaconScanAdapter.this.saveBeaconRecord(scanResult.getScanRecord().getBytes(), scanResult.getRssi(), lValueOf);
            }
        };
        if (this.mBluetoothAdapter.getBluetoothLeScanner() == null) {
            return false;
        }
        BLog.i(TAG, "Start BLE Scan");
        this.mBluetoothAdapter.getBluetoothLeScanner().startScan(this.mScanFilterList, this.mScanSettings, this.mScanCallback);
        this.mBleRestartHandler.postDelayed(this.mBleRestartRunnable, SpoofingDetectorConfig.DEFAULT_FRESHNESS_THRESHOLD_MS);
        return true;
    }

    private boolean stopBleScan() {
        if (this.mBluetoothAdapter.getBluetoothLeScanner() == null || this.mScanCallback == null) {
            return false;
        }
        BLog.i(TAG, "Stop BLE Scan");
        this.mBluetoothAdapter.getBluetoothLeScanner().stopScan(this.mScanCallback);
        return true;
    }

    @VisibleForTesting
    public void restartBleScan() {
        BLog.i(TAG, "Restart BLE scan");
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled() || this.mBluetoothAdapter.getBluetoothLeScanner() == null || this.mScanCallback == null || this.mScanFilterList == null || this.mScanSettings == null) {
            BLog.i(TAG, "Abort restarting BLE scan due to missing attributes");
            return;
        }
        this.mBluetoothAdapter.getBluetoothLeScanner().stopScan(this.mScanCallback);
        this.mBluetoothAdapter.getBluetoothLeScanner().startScan(this.mScanFilterList, this.mScanSettings, this.mScanCallback);
        this.mBleRestartHandler.postDelayed(this.mBleRestartRunnable, SpoofingDetectorConfig.DEFAULT_FRESHNESS_THRESHOLD_MS);
    }

    @VisibleForTesting
    public void setScanSettings(ScanSettings scanSettings) {
        this.mScanSettings = scanSettings;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039 A[Catch: Exception -> 0x000f, TRY_LEAVE, TryCatch #0 {Exception -> 0x000f, blocks: (B:3:0x0003, B:5:0x0009, B:9:0x0011, B:11:0x0023, B:18:0x0039, B:13:0x002a, B:15:0x0030), top: B:23:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e A[RETURN] */
    @Override // com.amazon.lastmile.iot.beacon.detection.scanadapter.BeaconScanAdapter
    public boolean startScan() {
        boolean z2;
        try {
            if (!isBluetoothBleSupported()) {
                BLog.e(TAG, "BLE is not supported on this device");
                return false;
            }
            BluetoothAdapter adapter = ((BluetoothManager) this.mContext.getSystemService(DeviceInformationInspector.BLUETOOTH)).getAdapter();
            this.mBluetoothAdapter = adapter;
            if (adapter != null) {
                if (adapter.isEnabled()) {
                    z2 = true;
                } else {
                    BLog.e(TAG, "Bluetooth is not enabled");
                }
                if (z2) {
                    return startBleScan();
                }
                return z2;
            }
            BLog.e(TAG, "Bluetooth adapter is null");
            z2 = false;
            if (z2) {
                return startBleScan();
            }
            return z2;
        } catch (Exception e2) {
            BLog.e(TAG, e2.getMessage());
            return false;
        }
    }

    @Override // com.amazon.lastmile.iot.beacon.detection.scanadapter.BeaconScanAdapter
    public boolean stopScan() {
        boolean zStopBleScan = false;
        try {
            if (this.mBleRestartRunnable != null) {
                BLog.d(TAG, "Remove BLE restart callback");
                this.mBleRestartHandler.removeCallbacks(this.mBleRestartRunnable);
            }
            if (!isBluetoothBleSupported()) {
                BLog.e(TAG, "BLE is not supported on this device");
                return false;
            }
            BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
            if (bluetoothAdapter != null) {
                zStopBleScan = bluetoothAdapter.isEnabled() ? stopBleScan() : false;
                this.mBluetoothAdapter.cancelDiscovery();
                this.mBluetoothAdapter = null;
            }
            return zStopBleScan;
        } catch (Exception e2) {
            BLog.e(TAG, e2.getMessage());
            return false;
        }
    }
}
