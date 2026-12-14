package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface Preferences {
    boolean getBoolean(String str, boolean z2);

    float getFloat(String str, float f2);

    int getInt(String str, int i2);

    long getLong(String str, long j2);

    String getString(String str, String str2);

    void putBoolean(String str, boolean z2);

    void putFloat(String str, float f2);

    void putInt(String str, int i2);

    void putLong(String str, long j2);

    void putString(String str, String str2);
}
