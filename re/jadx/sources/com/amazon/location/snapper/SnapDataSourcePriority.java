package com.amazon.location.snapper;

import com.amazon.geo.client.navigation.ECSnapDataSource;
import com.amazon.geo.client.navigation.ECSnapDataSourcePriority;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapDataSourcePriority.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\r\u0010\r\u001a\u00020\bH\u0000¢\u0006\u0002\b\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/location/snapper/SnapDataSourcePriority;", "", "primarySource", "Lcom/amazon/location/snapper/SnapDataSource;", "secondarySource", "<init>", "(Lcom/amazon/location/snapper/SnapDataSource;Lcom/amazon/location/snapper/SnapDataSource;)V", "ecSnapDataSourcePriority", "Lcom/amazon/geo/client/navigation/ECSnapDataSourcePriority;", "(Lcom/amazon/geo/client/navigation/ECSnapDataSourcePriority;)V", "getPrimarySource", "()Lcom/amazon/location/snapper/SnapDataSource;", "getSecondarySource", "toECSnapDataSourcePriority", "toECSnapDataSourcePriority$LocationAndroidSDK_release", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SnapDataSourcePriority {
    private final SnapDataSource primarySource;
    private final SnapDataSource secondarySource;

    /* JADX WARN: Illegal instructions before constructor call */
    public SnapDataSourcePriority(ECSnapDataSourcePriority ecSnapDataSourcePriority) {
        Intrinsics.checkNotNullParameter(ecSnapDataSourcePriority, "ecSnapDataSourcePriority");
        SnapDataSource.Companion companion = SnapDataSource.INSTANCE;
        ECSnapDataSource primarySource = ecSnapDataSourcePriority.getPrimarySource();
        Intrinsics.checkNotNullExpressionValue(primarySource, "getPrimarySource(...)");
        SnapDataSource snapDataSourceFromECSnapDataSource$LocationAndroidSDK_release = companion.fromECSnapDataSource$LocationAndroidSDK_release(primarySource);
        ECSnapDataSource secondarySource = ecSnapDataSourcePriority.getSecondarySource();
        this(snapDataSourceFromECSnapDataSource$LocationAndroidSDK_release, secondarySource != null ? companion.fromECSnapDataSource$LocationAndroidSDK_release(secondarySource) : null);
    }

    public SnapDataSourcePriority(SnapDataSource primarySource, SnapDataSource snapDataSource) {
        Intrinsics.checkNotNullParameter(primarySource, "primarySource");
        this.primarySource = primarySource;
        this.secondarySource = snapDataSource;
    }

    public /* synthetic */ SnapDataSourcePriority(SnapDataSource snapDataSource, SnapDataSource snapDataSource2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(snapDataSource, (i2 & 2) != 0 ? null : snapDataSource2);
    }

    public static /* synthetic */ SnapDataSourcePriority copy$default(SnapDataSourcePriority snapDataSourcePriority, SnapDataSource snapDataSource, SnapDataSource snapDataSource2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            snapDataSource = snapDataSourcePriority.primarySource;
        }
        if ((i2 & 2) != 0) {
            snapDataSource2 = snapDataSourcePriority.secondarySource;
        }
        return snapDataSourcePriority.copy(snapDataSource, snapDataSource2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SnapDataSource getPrimarySource() {
        return this.primarySource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SnapDataSource getSecondarySource() {
        return this.secondarySource;
    }

    public final SnapDataSourcePriority copy(SnapDataSource primarySource, SnapDataSource secondarySource) {
        Intrinsics.checkNotNullParameter(primarySource, "primarySource");
        return new SnapDataSourcePriority(primarySource, secondarySource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnapDataSourcePriority)) {
            return false;
        }
        SnapDataSourcePriority snapDataSourcePriority = (SnapDataSourcePriority) other;
        return this.primarySource == snapDataSourcePriority.primarySource && this.secondarySource == snapDataSourcePriority.secondarySource;
    }

    public final SnapDataSource getPrimarySource() {
        return this.primarySource;
    }

    public final SnapDataSource getSecondarySource() {
        return this.secondarySource;
    }

    public int hashCode() {
        int iHashCode = this.primarySource.hashCode() * 31;
        SnapDataSource snapDataSource = this.secondarySource;
        return iHashCode + (snapDataSource == null ? 0 : snapDataSource.hashCode());
    }

    public final ECSnapDataSourcePriority toECSnapDataSourcePriority$LocationAndroidSDK_release() {
        ECSnapDataSource eCSnapDataSource$LocationAndroidSDK_release = this.primarySource.toECSnapDataSource$LocationAndroidSDK_release();
        SnapDataSource snapDataSource = this.secondarySource;
        return new ECSnapDataSourcePriority(eCSnapDataSource$LocationAndroidSDK_release, snapDataSource != null ? snapDataSource.toECSnapDataSource$LocationAndroidSDK_release() : null);
    }

    public String toString() {
        return "SnapDataSourcePriority(primarySource=" + this.primarySource + ", secondarySource=" + this.secondarySource + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
