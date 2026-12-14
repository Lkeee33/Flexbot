package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.manager.DeviceBootSessionProvider;

/* JADX INFO: loaded from: classes28.dex */
public class SntpAttributeStore {
    static final String KEY_CURRENT_HOST_INDEX = "currentHostIndex";
    static final String KEY_SKEW_SAVE_SESSION_ID = "skewValueSessionId";
    static final String KEY_SKEW_VALUE = "skewValue";
    static final String SNTP_ATTRIBUTE_STORE_FILE_NAME = "SntpAttributeSharedPrefs";
    private final Context context;
    private final DeviceBootSessionProvider mDeviceBootSessionProvider;

    public SntpAttributeStore(Context context, DeviceBootSessionProvider deviceBootSessionProvider) {
        this.context = context;
        this.mDeviceBootSessionProvider = deviceBootSessionProvider;
    }

    private SharedPreferences getPrefs() {
        return this.context.getSharedPreferences(SNTP_ATTRIBUTE_STORE_FILE_NAME, 0);
    }

    public int getCurrentHostIndex() {
        return getPrefs().getInt(KEY_CURRENT_HOST_INDEX, 0);
    }

    public long getSkew() {
        long j2 = getPrefs().getLong(KEY_SKEW_VALUE, 0L);
        String string = getPrefs().getString(KEY_SKEW_SAVE_SESSION_ID, "");
        if (j2 <= 0 || !this.mDeviceBootSessionProvider.getSessionId().equals(string)) {
            return 0L;
        }
        return j2;
    }

    public void saveCurrentHostIndex(int i2) {
        getPrefs().edit().putInt(KEY_CURRENT_HOST_INDEX, i2).apply();
    }

    public void saveSkew(long j2) {
        getPrefs().edit().putLong(KEY_SKEW_VALUE, j2).putString(KEY_SKEW_SAVE_SESSION_ID, this.mDeviceBootSessionProvider.getSessionId()).apply();
    }
}
