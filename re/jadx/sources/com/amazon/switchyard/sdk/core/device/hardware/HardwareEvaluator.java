package com.amazon.switchyard.sdk.core.device.hardware;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes18.dex */
@SuppressLint({"all"})
public class HardwareEvaluator {
    public static final int CONFIGURATION_SCREENLAYOUT_SIZE_XLARGE = 4;
    public static final String EMULATOR_NUMBER_PREFIX = "1555521";
    public static final String KEYBOARD_UNDEFINED = "KEYBOARD_UNDEFINED";
    private static final String LOGTAG = "HardwareEvaluator";
    public static final String SCREENLAYOUT_SIZE_LARGE = "SCREENLAYOUT_SIZE_LARGE";
    public static final String SCREENLAYOUT_SIZE_NORMAL = "SCREENLAYOUT_SIZE_NORMAL";
    public static final String SCREENLAYOUT_SIZE_SMALL = "SCREENLAYOUT_SIZE_SMALL";
    public static final String SCREENLAYOUT_SIZE_UNDEFINED = "SCREENLAYOUT_SIZE_UNDEFINED";
    public static final String SCREENLAYOUT_SIZE_XLARGE = "SCREENLAYOUT_SIZE_XLARGE";
    public static final String TOUCHSCREEN_UNDEFINED = "TOUCHSCREEN_UNDEFINED";
    public static final String UNKNOWN = "unknown";
    private Context context;
    private TelephonyManager mTelephonyManager;

    public HardwareEvaluator(Context context) {
        this.context = context;
        this.mTelephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
    }

    private String getMappedConfigValue(Map<Integer, String> map, int i2, String str) {
        String str2 = map.get(Integer.valueOf(i2));
        return TextUtils.isEmpty(str2) ? str : str2;
    }

    private boolean hasPermission(String str) {
        return this.context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public String getAndroidId() {
        String string = Settings.System.getString(this.context.getContentResolver(), "android_id");
        return string == null ? "unknown" : string;
    }

    public int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    public synchronized long getAvailableBytesOnDevice() {
        long j2;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long availableBlocks = statFs.getAvailableBlocks();
        long blockSize = statFs.getBlockSize();
        j2 = availableBlocks * blockSize;
        String.format("Available blocks: %d, Block size: %d, Free: %d", Long.valueOf(availableBlocks), Long.valueOf(blockSize), Long.valueOf(j2));
        return j2;
    }

    public String getBoard() {
        return Build.BOARD;
    }

    public String getBrand() {
        return Build.BRAND;
    }

    public JSONArray getCellInfo() {
        JSONArray jSONArray = new JSONArray();
        if (this.mTelephonyManager != null) {
            CellLocation cellLocation = hasPermission("android.permission.ACCESS_FINE_LOCATION") ? this.mTelephonyManager.getCellLocation() : null;
            if (cellLocation != null) {
                jSONArray.put(cellLocation.toString());
            }
            List<CellInfo> allCellInfo = hasPermission("android.permission.ACCESS_FINE_LOCATION") ? this.mTelephonyManager.getAllCellInfo() : null;
            if (allCellInfo != null) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (cellInfo != null) {
                        jSONArray.put(cellInfo.toString());
                    }
                }
            }
        }
        return jSONArray;
    }

    @TargetApi(16)
    public String getCurrentSizeRangeLargest() {
        Point point = new Point();
        Point point2 = new Point();
        getLogicalDisplay().getCurrentSizeRange(point, point2);
        return point2.x + " , " + point2.y;
    }

    @TargetApi(16)
    public String getCurrentSizeRangeSmallest() {
        Point point = new Point();
        getLogicalDisplay().getCurrentSizeRange(point, new Point());
        return point.x + " , " + point.y;
    }

    public String getDevice() {
        return Build.DEVICE;
    }

    public String getDeviceId() {
        TelephonyManager telephonyManager;
        String deviceId;
        return (!hasPermission("android.permission.READ_PHONE_STATE") || (telephonyManager = this.mTelephonyManager) == null || (deviceId = telephonyManager.getDeviceId()) == null) ? "unknown" : deviceId;
    }

    public String getDisplay() {
        return Build.DISPLAY;
    }

    public DisplayMetrics getDisplayMetrics() {
        try {
            WindowManager windowManager = (WindowManager) this.context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics;
        } catch (Exception e2) {
            Log.e(LOGTAG, "Exception caught while trying to retrieve displayMetrics", e2);
            return null;
        }
    }

    public String getFingerprint() {
        return Build.FINGERPRINT;
    }

    public String getHardware() {
        return Build.HARDWARE;
    }

    @TargetApi(13)
    public int getHeightDisplay() {
        Display logicalDisplay = getLogicalDisplay();
        Point point = new Point();
        logicalDisplay.getSize(point);
        return point.y;
    }

    public String getId() {
        return Build.ID;
    }

    public Display getLogicalDisplay() {
        return ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
    }

    public String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public String getModel() {
        return Build.MODEL;
    }

    public String getProduct() {
        return Build.PRODUCT;
    }

    @TargetApi(17)
    public DisplayMetrics getRealDisplayMetrics() {
        WindowManager windowManager = (WindowManager) this.context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    public String getReleaseVersion() {
        return Build.VERSION.RELEASE;
    }

    public String getScreenLayoutConfiguration() {
        int i2 = this.context.getResources().getConfiguration().screenLayout & 15;
        if (i2 == 1) {
            return SCREENLAYOUT_SIZE_SMALL;
        }
        if (i2 == 2) {
            return SCREENLAYOUT_SIZE_NORMAL;
        }
        if (i2 != 3) {
            return i2 != 4 ? SCREENLAYOUT_SIZE_UNDEFINED : SCREENLAYOUT_SIZE_XLARGE;
        }
        return SCREENLAYOUT_SIZE_LARGE;
    }

    public String getSerial() {
        return Build.SERIAL;
    }

    public long getTotalRam() {
        ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    @TargetApi(13)
    public int getWidthDisplay() {
        Display logicalDisplay = getLogicalDisplay();
        Point point = new Point();
        logicalDisplay.getSize(point);
        return point.x;
    }

    public boolean isBlueToothSupported() {
        return this.context.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
    }

    public boolean isEmulator() {
        TelephonyManager telephonyManager = this.mTelephonyManager;
        if (telephonyManager == null) {
            return false;
        }
        try {
            String line1Number = telephonyManager.getLine1Number();
            return line1Number != null && line1Number.startsWith(EMULATOR_NUMBER_PREFIX);
        } catch (SecurityException unused) {
        }
    }

    public boolean isMobileDataSupported() {
        NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY)).getAllNetworkInfo();
        if (allNetworkInfo == null) {
            return false;
        }
        for (NetworkInfo networkInfo : allNetworkInfo) {
            if (networkInfo != null && networkInfo.getType() == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isNfcCapable() {
        NfcAdapter defaultAdapter = ((NfcManager) this.context.getSystemService("nfc")).getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }
}
