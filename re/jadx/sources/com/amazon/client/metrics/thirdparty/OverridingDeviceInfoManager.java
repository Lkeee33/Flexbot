package com.amazon.client.metrics.thirdparty;

import a.Z$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.client.metrics.thirdparty.utils.DeviceCategoryUtil;
import com.amazon.device.utils.thirdparty.DeviceUtil;
import com.amazon.dp.logger.DPLogger;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public class OverridingDeviceInfoManager extends AndroidDeviceInfoManager {
    private static final String LEGACY_DEVICE_ID_KEYNAME = "secondaryUUID";
    protected static final String SHARED_PREFS_FILENAME = "com.amazon.client.metrics";
    protected static final DPLogger log = new DPLogger();
    protected String mCachedCustomerID;
    protected String mCachedDSN;
    protected String mCachedSessionID;
    private Context mContext;
    protected String mLegacyDeviceID;
    protected SharedPreferences mSharedPrefs;
    protected String mSharedPrefsCustomerIDKey;
    protected String mSharedPrefsDSNKey;
    protected String mSharedPrefsSessionIDKey;
    private final boolean mUseRealDSN;

    public OverridingDeviceInfoManager(Context context, DeviceUtil deviceUtil, String str, String str2, String str3, boolean z2) {
        super(deviceUtil);
        this.mUseRealDSN = z2;
        this.mContext = context;
        initialize(context, str, str2, str3, z2);
    }

    public OverridingDeviceInfoManager(Context context, DeviceUtil deviceUtil, Map<String, String> map, String str, String str2, String str3, boolean z2) {
        super(deviceUtil, map);
        this.mUseRealDSN = z2;
        this.mContext = context;
        initialize(context, str, str2, str3, z2);
    }

    private String getOrCreateCustomerIDSharedPref(String str) {
        String string = this.mSharedPrefs.getString(str, null);
        DPLogger dPLogger = log;
        dPLogger.debug("getOrCreateCustomerIDSharedPref", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Obtained CustomerID: ", string), new Object[0]);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        dPLogger.debug("getOrCreateCustomerIDSharedPref", "CID is empty", new Object[0]);
        String strCreateCustomerID = super.createCustomerID();
        dPLogger.debug("getOrCreateCustomerIDSharedPref", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Created CustomerID: ", strCreateCustomerID), new Object[0]);
        saveToSharedPref(str, strCreateCustomerID);
        return strCreateCustomerID;
    }

    private String getOrCreateDSNSharedPref(String str) {
        String string = this.mSharedPrefs.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strCreateRandomDSN = super.createRandomDSN();
        saveToSharedPref(str, strCreateRandomDSN);
        return strCreateRandomDSN;
    }

    private String getOrCreateSessionIDSharedPref(String str) {
        String string = this.mSharedPrefs.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strCreateSessionId = super.createSessionId();
        saveToSharedPref(str, strCreateSessionId);
        return strCreateSessionId;
    }

    private void initialize(Context context, String str, String str2, String str3, boolean z2) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        this.mSharedPrefsDSNKey = str;
        this.mSharedPrefsSessionIDKey = str2;
        this.mSharedPrefsCustomerIDKey = str3;
        this.mSharedPrefs = context.getSharedPreferences(SHARED_PREFS_FILENAME, 0);
        this.mCachedDSN = getOrCreateDSNSharedPref(this.mSharedPrefsDSNKey);
        this.mCachedSessionID = getOrCreateSessionIDSharedPref(this.mSharedPrefsSessionIDKey);
        this.mCachedCustomerID = getOrCreateCustomerIDSharedPref(this.mSharedPrefsCustomerIDKey);
        this.mLegacyDeviceID = getLegacyDSNSharedPref();
    }

    private void saveToSharedPref(String str, String str2) {
        Z$$ExternalSyntheticOutline0.m(this.mSharedPrefs, str, str2);
    }

    @Override // com.amazon.client.metrics.thirdparty.AndroidDeviceInfoManager
    public String getCustomerID() {
        if (!this.mDeviceUtil.isDeviceSerialNumberAnonymous()) {
            return super.getCustomerID();
        }
        if (this.mCachedCustomerID == null) {
            log.debug("getCustomerId", "Cached customer id is null. Creating a new one", new Object[0]);
            this.mCachedCustomerID = getOrCreateCustomerIDSharedPref(this.mSharedPrefsCustomerIDKey);
        }
        return this.mCachedCustomerID;
    }

    @Override // com.amazon.client.metrics.thirdparty.AndroidDeviceInfoManager, com.amazon.client.metrics.thirdparty.DeviceInfoManager
    public MetricsDeviceInfo getDeviceInfo() {
        super.getDeviceInfo();
        if (this.mLegacyDeviceID != null && DeviceCategoryUtil.TABLET.equals(DeviceCategoryUtil.getDeviceCategory(this.mContext))) {
            addToMetricsDeviceInfo(MetricsConfiguration.LEGACY_DEVICE_ID, this.mLegacyDeviceID);
        }
        return this.mMetricsDeviceInfo;
    }

    @Override // com.amazon.client.metrics.thirdparty.AndroidDeviceInfoManager
    public String getDeviceSerialNumber() {
        if (this.mUseRealDSN) {
            return this.mDeviceUtil.fetchDeviceSerialNumber();
        }
        if (!this.mDeviceUtil.isDeviceSerialNumberAnonymous()) {
            return super.getDeviceSerialNumber();
        }
        log.debug("getDeviceSerialNumber", "Returning unique device id for non-anonymous metrics", new Object[0]);
        if (this.mCachedDSN == null) {
            this.mCachedDSN = getOrCreateDSNSharedPref(this.mSharedPrefsDSNKey);
        }
        return this.mCachedDSN;
    }

    public String getLegacyDSNSharedPref() {
        return this.mSharedPrefs.getString(LEGACY_DEVICE_ID_KEYNAME, null);
    }

    @Override // com.amazon.client.metrics.thirdparty.AndroidDeviceInfoManager
    public String getSessionID() {
        if (!this.mDeviceUtil.isDeviceSerialNumberAnonymous()) {
            return super.getSessionID();
        }
        log.debug("getSessionID", "Returning unique session id for non-anonymous metrics", new Object[0]);
        if (this.mCachedSessionID == null) {
            this.mCachedSessionID = getOrCreateSessionIDSharedPref(this.mSharedPrefsSessionIDKey);
        }
        return this.mCachedSessionID;
    }
}
