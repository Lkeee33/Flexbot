package com.amazon.rabbit.android.data.weblabs;

import android.content.Context;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class WeblabLocalOverrideStore {
    private static final String SHARED_PREF_FILE = "weblab_overrides";
    private final Context mContext;
    private final String mFilename = SHARED_PREF_FILE;

    @Inject
    public WeblabLocalOverrideStore(Context context) {
        this.mContext = context;
    }

    public void deleteOverride(WeblabId weblabId) {
        this.mContext.getSharedPreferences(this.mFilename, 0).edit().remove(weblabId.getName()).apply();
    }

    public String getOverride(WeblabId weblabId) {
        return this.mContext.getSharedPreferences(this.mFilename, 0).getString(weblabId.getName(), null);
    }

    public void storeOverride(WeblabId weblabId, String str) {
        this.mContext.getSharedPreferences(this.mFilename, 0).edit().putString(weblabId.getName(), str).apply();
    }
}
