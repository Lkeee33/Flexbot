package com.amazon.geo.mapsv2.external;

import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsMessageBusAdapter.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/geo/mapsv2/external/MapsClaimCheckConfig;", "", "forcing", "", "extension", "", "compression", "Lcom/amazon/geo/mapsv2/external/MapsCompression;", "<init>", "(ZLjava/lang/String;Lcom/amazon/geo/mapsv2/external/MapsCompression;)V", "getForcing", "()Z", "getExtension", "()Ljava/lang/String;", "getCompression", "()Lcom/amazon/geo/mapsv2/external/MapsCompression;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapsClaimCheckConfig {
    private final MapsCompression compression;
    private final String extension;
    private final boolean forcing;

    public MapsClaimCheckConfig() {
        this(false, null, null, 7, null);
    }

    public MapsClaimCheckConfig(boolean z2, String str, MapsCompression compression) {
        Intrinsics.checkNotNullParameter(compression, "compression");
        this.forcing = z2;
        this.extension = str;
        this.compression = compression;
    }

    public /* synthetic */ MapsClaimCheckConfig(boolean z2, String str, MapsCompression mapsCompression, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? MapsCompression.NONE : mapsCompression);
    }

    public static /* synthetic */ MapsClaimCheckConfig copy$default(MapsClaimCheckConfig mapsClaimCheckConfig, boolean z2, String str, MapsCompression mapsCompression, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = mapsClaimCheckConfig.forcing;
        }
        if ((i2 & 2) != 0) {
            str = mapsClaimCheckConfig.extension;
        }
        if ((i2 & 4) != 0) {
            mapsCompression = mapsClaimCheckConfig.compression;
        }
        return mapsClaimCheckConfig.copy(z2, str, mapsCompression);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getForcing() {
        return this.forcing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MapsCompression getCompression() {
        return this.compression;
    }

    public final MapsClaimCheckConfig copy(boolean forcing, String extension, MapsCompression compression) {
        Intrinsics.checkNotNullParameter(compression, "compression");
        return new MapsClaimCheckConfig(forcing, extension, compression);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapsClaimCheckConfig)) {
            return false;
        }
        MapsClaimCheckConfig mapsClaimCheckConfig = (MapsClaimCheckConfig) other;
        return this.forcing == mapsClaimCheckConfig.forcing && Intrinsics.areEqual(this.extension, mapsClaimCheckConfig.extension) && this.compression == mapsClaimCheckConfig.compression;
    }

    public final MapsCompression getCompression() {
        return this.compression;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final boolean getForcing() {
        return this.forcing;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.forcing) * 31;
        String str = this.extension;
        return this.compression.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        boolean z2 = this.forcing;
        String str = this.extension;
        MapsCompression mapsCompression = this.compression;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("MapsClaimCheckConfig(forcing=", ", extension=", str, ", compression=", z2);
        sbM.append(mapsCompression);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
