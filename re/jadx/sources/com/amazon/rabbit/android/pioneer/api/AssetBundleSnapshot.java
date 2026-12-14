package com.amazon.rabbit.android.pioneer.api;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetBundleSnapshot.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/AssetBundleSnapshot;", "", "version", "Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "contractVersion", "", "<init>", "(Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;I)V", "getVersion", "()Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "getContractVersion", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AssetBundleSnapshot {
    public static final int $stable = 0;
    private final int contractVersion;
    private final BundleVersion version;

    public AssetBundleSnapshot(BundleVersion version, int i2) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.version = version;
        this.contractVersion = i2;
    }

    public static /* synthetic */ AssetBundleSnapshot copy$default(AssetBundleSnapshot assetBundleSnapshot, BundleVersion bundleVersion, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bundleVersion = assetBundleSnapshot.version;
        }
        if ((i3 & 2) != 0) {
            i2 = assetBundleSnapshot.contractVersion;
        }
        return assetBundleSnapshot.copy(bundleVersion, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BundleVersion getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getContractVersion() {
        return this.contractVersion;
    }

    public final AssetBundleSnapshot copy(BundleVersion version, int contractVersion) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new AssetBundleSnapshot(version, contractVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetBundleSnapshot)) {
            return false;
        }
        AssetBundleSnapshot assetBundleSnapshot = (AssetBundleSnapshot) other;
        return Intrinsics.areEqual(this.version, assetBundleSnapshot.version) && this.contractVersion == assetBundleSnapshot.contractVersion;
    }

    public final int getContractVersion() {
        return this.contractVersion;
    }

    public final BundleVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Integer.hashCode(this.contractVersion) + (this.version.hashCode() * 31);
    }

    public String toString() {
        return "AssetBundleSnapshot(version=" + this.version + ", contractVersion=" + this.contractVersion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
