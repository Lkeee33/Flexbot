package com.amazon.rabbit.android.data.remoteconfig;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRemoteFeatureOverrideStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/data/remoteconfig/LocalRemoteFeatureOverrideStore;", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeatureOverrideStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "storeBooleanOverride", "", "feature", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "enabled", "", "storeDoubleOverride", "double", "", "storeStringOverride", "string", "", "deleteOverride", "isOverridden", "isEnabled", "getDouble", "getString", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LocalRemoteFeatureOverrideStore implements RemoteFeatureOverrideStore {
    private static final String SHARED_PREF_FILE = "remote_feature_overrides";
    private final Context context;
    public static final int $stable = 8;

    @Inject
    public LocalRemoteFeatureOverrideStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public void deleteOverride(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.context.getSharedPreferences(SHARED_PREF_FILE, 0).edit().remove(feature.getId()).apply();
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public double getDouble(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        String string = this.context.getSharedPreferences(SHARED_PREF_FILE, 0).getString(feature.getId(), "0.0");
        if (string != null) {
            return Double.parseDouble(string);
        }
        return 0.0d;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public String getString(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        String string = this.context.getSharedPreferences(SHARED_PREF_FILE, 0).getString(feature.getId(), "");
        return string == null ? "" : string;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public boolean isEnabled(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return this.context.getSharedPreferences(SHARED_PREF_FILE, 0).getBoolean(feature.getId(), false);
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public boolean isOverridden(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return this.context.getSharedPreferences(SHARED_PREF_FILE, 0).contains(feature.getId());
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public void storeBooleanOverride(RemoteConfigId feature, boolean enabled) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.context.getSharedPreferences(SHARED_PREF_FILE, 0).edit().putBoolean(feature.getId(), enabled).apply();
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public void storeDoubleOverride(RemoteConfigId feature, double d2) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.context.getSharedPreferences(SHARED_PREF_FILE, 0).edit().putString(feature.getId(), String.valueOf(d2)).apply();
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteFeatureOverrideStore
    public void storeStringOverride(RemoteConfigId feature, String string) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(string, "string");
        this.context.getSharedPreferences(SHARED_PREF_FILE, 0).edit().putString(feature.getId(), string).apply();
    }
}
