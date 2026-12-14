package com.amazon.device.utils.thirdparty;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.os.Build;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes23.dex */
public abstract class AbstractDeviceUtil extends ContentObserver implements DeviceUtil {
    private static final String DEFAULT_CLICKSTREAM_CUSTOMER_ID = "clickstreamCustomerID";
    private static final String DEFAULT_CLICKSTREAM_SESSION_ID = "clickstreamSessionID";
    private static final String SHARED_PREF_FILENAME = "com.amazon.device.utils";
    private static final String TAG = "AbstractDeviceUtil";
    private static String sCustomerID;
    private static String sSessionID;
    private String mRemoteIP;
    protected final SharedPreferences mSharedPrefs;
    private String mUserAgent;

    public AbstractDeviceUtil(Context context) {
        super(null);
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.mSharedPrefs = context.getSharedPreferences(SHARED_PREF_FILENAME, 0);
    }

    private void createRemoteIp() {
        this.mRemoteIP = "10.0.0.1";
    }

    private void createUserAgent() {
        if (fetchDeviceType() != null) {
            Locale locale = Locale.US;
            this.mUserAgent = Camera2CameraImpl$$ExternalSyntheticOutline1.m("::::::", fetchDeviceType(), ":::", Build.VERSION.INCREMENTAL);
        }
    }

    private static String getRandomDigitsUtil(int i2, Random random) {
        return String.format(Locale.US, "%0".concat(i2 + "d"), Integer.valueOf(random.nextInt(((int) Math.pow(10.0d, i2)) - 1)));
    }

    private static synchronized void initializeCustomerID(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(DEFAULT_CLICKSTREAM_CUSTOMER_ID, null);
        sCustomerID = string;
        if (string != null) {
            return;
        }
        sCustomerID = getRandomDigitsUtil(9, new Random());
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(DEFAULT_CLICKSTREAM_CUSTOMER_ID, sCustomerID);
        editorEdit.apply();
    }

    private static synchronized void initializeSessionID(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(DEFAULT_CLICKSTREAM_SESSION_ID, null);
        sSessionID = string;
        if (string != null) {
            return;
        }
        Random random = new Random();
        Locale locale = Locale.US;
        sSessionID = getRandomDigitsUtil(3, random) + "-" + getRandomDigitsUtil(7, random) + "-" + getRandomDigitsUtil(7, random);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(DEFAULT_CLICKSTREAM_SESSION_ID, sSessionID);
        editorEdit.apply();
    }

    @Override // com.amazon.device.utils.thirdparty.DeviceUtil
    public String fetchCustomerID() {
        if (sCustomerID == null) {
            initializeCustomerID(this.mSharedPrefs);
        }
        return sCustomerID;
    }

    @Override // com.amazon.device.utils.thirdparty.DeviceUtil
    public String fetchRemoteIP() {
        if (this.mRemoteIP == null) {
            createRemoteIp();
        }
        return this.mRemoteIP;
    }

    @Override // com.amazon.device.utils.thirdparty.DeviceUtil
    public String fetchSessionID() {
        if (sSessionID == null) {
            initializeSessionID(this.mSharedPrefs);
        }
        return sSessionID;
    }

    @Override // com.amazon.device.utils.thirdparty.DeviceUtil
    public String fetchSoftwareVersion() {
        return Build.VERSION.INCREMENTAL;
    }

    @Override // com.amazon.device.utils.thirdparty.DeviceUtil
    public String fetchUserAgent() {
        if (this.mUserAgent == null) {
            createUserAgent();
        }
        return this.mUserAgent;
    }

    @Override // com.amazon.device.utils.thirdparty.DeviceUtil
    public String getRandomDigits(int i2, SecureRandom secureRandom) {
        return getRandomDigitsUtil(i2, secureRandom);
    }

    public void shutdown() {
    }
}
