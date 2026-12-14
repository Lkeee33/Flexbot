package com.amazon.rabbit.android.util;

import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.android.log.RLog;
import com.google.common.base.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class CellularStateUtils {
    private static final String CDMA_TYPE = "CDMA";
    private static final String GSM_TYPE = "GSM";
    private static final String LTE_TYPE = "LTE";
    private static final int MAX_CELLULAR_DBM = -50;
    private static final int MIN_CELLULAR_DBM = -120;
    private static final String TAG = "CellularStateUtils";
    private static final String WCDMA_TYPE = "WCDMA";
    private static SignalStrength mSignalStrength;
    private final Context mContext;
    private PhoneStateListener mPhoneSignalStrengthStateListener = new PhoneStateListener() { // from class: com.amazon.rabbit.android.util.CellularStateUtils.1
        @Override // android.telephony.PhoneStateListener
        public void onDataConnectionStateChanged(int i2, int i3) {
            super.onDataConnectionStateChanged(i2, i3);
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            super.onSignalStrengthsChanged(signalStrength);
            CellularStateUtils.mSignalStrength = signalStrength;
        }
    };
    private TelephonyManager mTelephonyManager;

    public enum CellularQuality {
        NONE,
        POOR,
        GOOD,
        UNKNOWN,
        INVALID
    }

    public CellularStateUtils(Context context, TelephonyManager telephonyManager) {
        this.mContext = (Context) Preconditions.checkNotNull(context, "context must be provided");
        this.mTelephonyManager = telephonyManager;
    }

    private int getCDMASignalStrength() {
        SignalStrength signalStrength = mSignalStrength;
        if (signalStrength == null) {
            return -113;
        }
        return signalStrength.getCdmaDbm();
    }

    private int getGSMSignalStrength() {
        SignalStrength signalStrength = mSignalStrength;
        if (signalStrength == null) {
            return 99;
        }
        return signalStrength.getGsmSignalStrength();
    }

    private String validateSignalStrengthDbm(int i2) {
        if (i2 <= MAX_CELLULAR_DBM && i2 >= MIN_CELLULAR_DBM) {
            return String.valueOf(i2);
        }
        RLog.w(TAG, "%d dBm value isn't within valid range, returning INVALID", Integer.valueOf(i2));
        return CellularQuality.INVALID.name();
    }

    public void deregisterListener() {
        this.mTelephonyManager.listen(this.mPhoneSignalStrengthStateListener, 0);
    }

    public String getCarrierName() {
        return TextUtils.isEmpty(this.mTelephonyManager.getNetworkOperatorName()) ? CellularQuality.UNKNOWN.name() : this.mTelephonyManager.getNetworkOperatorName();
    }

    public CellularQuality getCellularQuality() {
        SignalStrength signalStrength = mSignalStrength;
        if (signalStrength == null) {
            return CellularQuality.UNKNOWN;
        }
        if (!signalStrength.isGsm()) {
            int cDMASignalStrength = getCDMASignalStrength();
            if (cDMASignalStrength <= -113) {
                return CellularQuality.NONE;
            }
            return (cDMASignalStrength <= -113 || cDMASignalStrength > -103) ? CellularQuality.GOOD : CellularQuality.POOR;
        }
        int gSMSignalStrength = getGSMSignalStrength();
        if (gSMSignalStrength <= 0) {
            return CellularQuality.NONE;
        }
        if (gSMSignalStrength < 5) {
            return CellularQuality.POOR;
        }
        return gSMSignalStrength < 32 ? CellularQuality.GOOD : CellularQuality.UNKNOWN;
    }

    public String getCellularType() {
        SignalStrength signalStrength = mSignalStrength;
        if (signalStrength == null) {
            return CellularQuality.UNKNOWN.name();
        }
        return signalStrength.isGsm() ? GSM_TYPE : CDMA_TYPE;
    }

    public String getSignalStrengthDbm() {
        String str;
        CellSignalStrength cellSignalStrength;
        if (this.mTelephonyManager == null) {
            RLog.i(TAG, "Unable to get dBm signal level, telephony manager is null");
            return CellularQuality.UNKNOWN.name();
        }
        List<CellInfo> allCellInfo = ContextCompat.checkSelfPermission(this.mContext, "android.permission.ACCESS_FINE_LOCATION") == 0 ? this.mTelephonyManager.getAllCellInfo() : null;
        if (allCellInfo == null || allCellInfo.isEmpty()) {
            RLog.i(TAG, "Cell information list is null or empty, returning UNKNOWN");
            return CellularQuality.UNKNOWN.name();
        }
        for (CellInfo cellInfo : allCellInfo) {
            if (cellInfo.isRegistered()) {
                if (cellInfo instanceof CellInfoGsm) {
                    cellSignalStrength = ((CellInfoGsm) cellInfo).getCellSignalStrength();
                    str = GSM_TYPE;
                } else if (cellInfo instanceof CellInfoLte) {
                    cellSignalStrength = ((CellInfoLte) cellInfo).getCellSignalStrength();
                    str = LTE_TYPE;
                } else if (cellInfo instanceof CellInfoCdma) {
                    cellSignalStrength = ((CellInfoCdma) cellInfo).getCellSignalStrength();
                    str = CDMA_TYPE;
                } else if (cellInfo instanceof CellInfoWcdma) {
                    cellSignalStrength = ((CellInfoWcdma) cellInfo).getCellSignalStrength();
                    str = WCDMA_TYPE;
                } else {
                    str = "";
                    cellSignalStrength = null;
                }
                if (cellSignalStrength != null && !TextUtils.isEmpty(str)) {
                    int dbm = cellSignalStrength.getDbm();
                    RLog.i(TAG, "Cellular signal strength for %s [%d dBm]", str, Integer.valueOf(dbm));
                    return validateSignalStrengthDbm(dbm);
                }
            }
        }
        return CellularQuality.UNKNOWN.name();
    }

    public boolean isCellularAvailable() {
        return (getCellularQuality().equals(CellularQuality.NONE) || getCellularQuality().equals(CellularQuality.UNKNOWN)) ? false : true;
    }

    public void registerListener() {
        this.mTelephonyManager.listen(this.mPhoneSignalStrengthStateListener, 256);
    }
}
