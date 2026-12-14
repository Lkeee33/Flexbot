package com.amazon.device.crashmanager.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes23.dex */
public class CrashDescriptor3rdPartyDedupeUtil implements CrashDescriptorDedupeUtil {
    private static final String KEY_SEPARATOR = "#";
    private final SharedPreferences mSharedPreferences;

    public CrashDescriptor3rdPartyDedupeUtil(SharedPreferences sharedPreferences) {
        this.mSharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void clearAll() {
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public boolean contains(String str, String str2) {
        return this.mSharedPreferences.contains(Exif$$ExternalSyntheticOutline0.m(str, "#", str2));
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public int getCount(String str, String str2) {
        return this.mSharedPreferences.getInt(Exif$$ExternalSyntheticOutline0.m(str, "#", str2), 0);
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void increaseCounter(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String strM = Exif$$ExternalSyntheticOutline0.m(str, "#", str2);
        if (!this.mSharedPreferences.contains(strM)) {
            this.mSharedPreferences.edit().putInt(strM, 1).commit();
        } else {
            this.mSharedPreferences.edit().putInt(strM, this.mSharedPreferences.getInt(strM, 0) + 1).commit();
        }
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void persistCrashDescriptors() {
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void prune(String str, String str2) {
        this.mSharedPreferences.edit().remove(Exif$$ExternalSyntheticOutline0.m(str, "#", str2)).commit();
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void prune(String str, String str2, int i2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String strM = Exif$$ExternalSyntheticOutline0.m(str, "#", str2);
        if (this.mSharedPreferences.contains(strM)) {
            int i3 = this.mSharedPreferences.getInt(strM, 0);
            if (i2 >= i3) {
                this.mSharedPreferences.edit().remove(strM).commit();
            } else {
                this.mSharedPreferences.edit().putInt(strM, i3 - i2).commit();
            }
        }
    }
}
