package com.amazon.rabbit.android.raus.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrationConfiguration.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/raus/model/AssetConfiguration;", "", UriUtil.LOCAL_ASSET_SCHEME, "Lcom/amazon/rabbit/android/raus/model/AssetInfo;", "syncStrategy", "Lcom/amazon/rabbit/android/raus/model/SyncStrategy;", "<init>", "(Lcom/amazon/rabbit/android/raus/model/AssetInfo;Lcom/amazon/rabbit/android/raus/model/SyncStrategy;)V", "getAsset", "()Lcom/amazon/rabbit/android/raus/model/AssetInfo;", "getSyncStrategy", "()Lcom/amazon/rabbit/android/raus/model/SyncStrategy;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AssetConfiguration {
    private final AssetInfo asset;
    private final SyncStrategy syncStrategy;

    public AssetConfiguration(AssetInfo asset, SyncStrategy syncStrategy) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.asset = asset;
        this.syncStrategy = syncStrategy;
    }

    public /* synthetic */ AssetConfiguration(AssetInfo assetInfo, SyncStrategy syncStrategy, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(assetInfo, (i2 & 2) != 0 ? null : syncStrategy);
    }

    public static /* synthetic */ AssetConfiguration copy$default(AssetConfiguration assetConfiguration, AssetInfo assetInfo, SyncStrategy syncStrategy, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            assetInfo = assetConfiguration.asset;
        }
        if ((i2 & 2) != 0) {
            syncStrategy = assetConfiguration.syncStrategy;
        }
        return assetConfiguration.copy(assetInfo, syncStrategy);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssetInfo getAsset() {
        return this.asset;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SyncStrategy getSyncStrategy() {
        return this.syncStrategy;
    }

    public final AssetConfiguration copy(AssetInfo asset, SyncStrategy syncStrategy) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        return new AssetConfiguration(asset, syncStrategy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetConfiguration)) {
            return false;
        }
        AssetConfiguration assetConfiguration = (AssetConfiguration) other;
        return Intrinsics.areEqual(this.asset, assetConfiguration.asset) && Intrinsics.areEqual(this.syncStrategy, assetConfiguration.syncStrategy);
    }

    public final AssetInfo getAsset() {
        return this.asset;
    }

    public final SyncStrategy getSyncStrategy() {
        return this.syncStrategy;
    }

    public int hashCode() {
        int iHashCode = this.asset.hashCode() * 31;
        SyncStrategy syncStrategy = this.syncStrategy;
        return iHashCode + (syncStrategy == null ? 0 : syncStrategy.hashCode());
    }

    public String toString() {
        return "AssetConfiguration(asset=" + this.asset + ", syncStrategy=" + this.syncStrategy + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
