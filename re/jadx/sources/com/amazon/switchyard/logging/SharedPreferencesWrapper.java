package com.amazon.switchyard.logging;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes18.dex */
class SharedPreferencesWrapper {
    static final String USER_ID = "userid";
    private final SharedPreferences sharedPreferences;

    @Inject
    public SharedPreferencesWrapper(Context context) {
        this.sharedPreferences = context.getSharedPreferences(BuildConfig.PREFERENCE_PATH, 0);
    }

    public void clearSharedPreferences() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public boolean getBoolean(String str, boolean z2) {
        return this.sharedPreferences.getBoolean(str, z2);
    }

    public int getInt(String str, int i2) {
        return this.sharedPreferences.getInt(str, i2);
    }

    public long getLong(String str, long j2) {
        return this.sharedPreferences.getLong(str, j2);
    }

    public String getString(String str, String str2) {
        return this.sharedPreferences.getString(str, str2);
    }

    public void putBoolean(String str, boolean z2) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, str, z2);
    }

    public void putInt(String str, int i2) {
        this.sharedPreferences.edit().putInt(str, i2).apply();
    }

    public void putLong(String str, long j2) {
        this.sharedPreferences.edit().putLong(str, j2).apply();
    }

    public void putString(String str, String str2) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.sharedPreferences, str, str2);
    }

    public void registerForUpdates(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
