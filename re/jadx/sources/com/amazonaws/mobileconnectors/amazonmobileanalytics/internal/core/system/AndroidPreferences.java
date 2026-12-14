package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class AndroidPreferences implements Preferences {
    private final SharedPreferences preferences;

    public AndroidPreferences(Context context, String str) {
        this.preferences = context.getSharedPreferences(str, 0);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public boolean getBoolean(String str, boolean z2) {
        return this.preferences.getBoolean(str, z2);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public float getFloat(String str, float f2) {
        return this.preferences.getFloat(str, f2);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public int getInt(String str, int i2) {
        return this.preferences.getInt(str, i2);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public long getLong(String str, long j2) {
        return this.preferences.getLong(str, j2);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public String getString(String str, String str2) {
        return this.preferences.getString(str, str2);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public void putBoolean(String str, boolean z2) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putBoolean(str, z2);
        editorEdit.commit();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public void putFloat(String str, float f2) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putFloat(str, f2);
        editorEdit.commit();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public void putInt(String str, int i2) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putInt(str, i2);
        editorEdit.commit();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public void putLong(String str, long j2) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putLong(str, j2);
        editorEdit.commit();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Preferences
    public void putString(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
