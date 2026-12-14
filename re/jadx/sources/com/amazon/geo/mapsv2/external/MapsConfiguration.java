package com.amazon.geo.mapsv2.external;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsMessageBusAdapter.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geo/mapsv2/external/MapsConfiguration;", "", "claimCheckConfig", "Lcom/amazon/geo/mapsv2/external/MapsClaimCheckConfig;", "<init>", "(Lcom/amazon/geo/mapsv2/external/MapsClaimCheckConfig;)V", "getClaimCheckConfig", "()Lcom/amazon/geo/mapsv2/external/MapsClaimCheckConfig;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapsConfiguration {
    private final MapsClaimCheckConfig claimCheckConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public MapsConfiguration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MapsConfiguration(MapsClaimCheckConfig claimCheckConfig) {
        Intrinsics.checkNotNullParameter(claimCheckConfig, "claimCheckConfig");
        this.claimCheckConfig = claimCheckConfig;
    }

    public /* synthetic */ MapsConfiguration(MapsClaimCheckConfig mapsClaimCheckConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new MapsClaimCheckConfig(false, null, null, 7, null) : mapsClaimCheckConfig);
    }

    public static /* synthetic */ MapsConfiguration copy$default(MapsConfiguration mapsConfiguration, MapsClaimCheckConfig mapsClaimCheckConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mapsClaimCheckConfig = mapsConfiguration.claimCheckConfig;
        }
        return mapsConfiguration.copy(mapsClaimCheckConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MapsClaimCheckConfig getClaimCheckConfig() {
        return this.claimCheckConfig;
    }

    public final MapsConfiguration copy(MapsClaimCheckConfig claimCheckConfig) {
        Intrinsics.checkNotNullParameter(claimCheckConfig, "claimCheckConfig");
        return new MapsConfiguration(claimCheckConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MapsConfiguration) && Intrinsics.areEqual(this.claimCheckConfig, ((MapsConfiguration) other).claimCheckConfig);
    }

    public final MapsClaimCheckConfig getClaimCheckConfig() {
        return this.claimCheckConfig;
    }

    public int hashCode() {
        return this.claimCheckConfig.hashCode();
    }

    public String toString() {
        return "MapsConfiguration(claimCheckConfig=" + this.claimCheckConfig + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
