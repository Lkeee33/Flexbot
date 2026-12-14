package com.amazon.device.crashmanager.source;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes23.dex */
public class SharedPreferencesSettingsStore implements SettingsStore {
    SharedPreferences mSharedPreferences;

    public SharedPreferencesSettingsStore(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            throw new IllegalArgumentException("SharedPreferences can not be null");
        }
        this.mSharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.device.crashmanager.source.SettingsStore
    public long getLong(SettingsStore.SettingsKey settingsKey, long j2) {
        return this.mSharedPreferences.getLong(settingsKey.toString(), j2);
    }

    @Override // com.amazon.device.crashmanager.source.SettingsStore
    public String getString(SettingsStore.SettingsKey settingsKey, String str) {
        return this.mSharedPreferences.getString(settingsKey.toString(), str);
    }

    @Override // com.amazon.device.crashmanager.source.SettingsStore
    public void saveLong(SettingsStore.SettingsKey settingsKey, long j2) {
        this.mSharedPreferences.edit().putLong(settingsKey.toString(), j2).apply();
    }

    @Override // com.amazon.device.crashmanager.source.SettingsStore
    public void saveString(SettingsStore.SettingsKey settingsKey, String str) {
        this.mSharedPreferences.edit().putString(settingsKey.toString(), str).apply();
    }
}
