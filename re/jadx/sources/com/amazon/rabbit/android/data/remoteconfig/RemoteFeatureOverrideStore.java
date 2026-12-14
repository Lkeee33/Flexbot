package com.amazon.rabbit.android.data.remoteconfig;

import kotlin.Metadata;

/* JADX INFO: compiled from: RemoteFeatureOverrideStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeatureOverrideStore;", "", "storeBooleanOverride", "", "feature", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "enabled", "", "storeDoubleOverride", "double", "", "storeStringOverride", "string", "", "deleteOverride", "isOverridden", "isEnabled", "getDouble", "getString", "RabbitAndroidRemoteConfig-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RemoteFeatureOverrideStore {
    void deleteOverride(RemoteConfigId feature);

    double getDouble(RemoteConfigId feature);

    String getString(RemoteConfigId feature);

    boolean isEnabled(RemoteConfigId feature);

    boolean isOverridden(RemoteConfigId feature);

    void storeBooleanOverride(RemoteConfigId feature, boolean enabled);

    void storeDoubleOverride(RemoteConfigId feature, double d2);

    void storeStringOverride(RemoteConfigId feature, String string);
}
