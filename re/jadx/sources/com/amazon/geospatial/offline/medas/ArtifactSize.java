package com.amazon.geospatial.offline.medas;

import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JF\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006 "}, d2 = {"Lcom/amazon/geospatial/offline/medas/ArtifactSize;", "", "mappackSize", "", "navpackSize", "tilepackSize", "totalSize", "bundleSize", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;JJ)V", "getMappackSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNavpackSize", "getTilepackSize", "getTotalSize", "()J", "getBundleSize", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;JJ)Lcom/amazon/geospatial/offline/medas/ArtifactSize;", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArtifactSize {
    private final long bundleSize;
    private final Long mappackSize;
    private final Long navpackSize;
    private final Long tilepackSize;
    private final long totalSize;

    public ArtifactSize(Long l2, Long l3, Long l4, long j2, long j3) {
        this.mappackSize = l2;
        this.navpackSize = l3;
        this.tilepackSize = l4;
        this.totalSize = j2;
        this.bundleSize = j3;
    }

    public /* synthetic */ ArtifactSize(Long l2, Long l3, Long l4, long j2, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l2, (i2 & 2) != 0 ? null : l3, (i2 & 4) != 0 ? null : l4, j2, j3);
    }

    public static /* synthetic */ ArtifactSize copy$default(ArtifactSize artifactSize, Long l2, Long l3, Long l4, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = artifactSize.mappackSize;
        }
        if ((i2 & 2) != 0) {
            l3 = artifactSize.navpackSize;
        }
        if ((i2 & 4) != 0) {
            l4 = artifactSize.tilepackSize;
        }
        if ((i2 & 8) != 0) {
            j2 = artifactSize.totalSize;
        }
        if ((i2 & 16) != 0) {
            j3 = artifactSize.bundleSize;
        }
        long j4 = j3;
        Long l5 = l4;
        return artifactSize.copy(l2, l3, l5, j2, j4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getMappackSize() {
        return this.mappackSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getNavpackSize() {
        return this.navpackSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTilepackSize() {
        return this.tilepackSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTotalSize() {
        return this.totalSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getBundleSize() {
        return this.bundleSize;
    }

    public final ArtifactSize copy(Long mappackSize, Long navpackSize, Long tilepackSize, long totalSize, long bundleSize) {
        return new ArtifactSize(mappackSize, navpackSize, tilepackSize, totalSize, bundleSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtifactSize)) {
            return false;
        }
        ArtifactSize artifactSize = (ArtifactSize) other;
        return Intrinsics.areEqual(this.mappackSize, artifactSize.mappackSize) && Intrinsics.areEqual(this.navpackSize, artifactSize.navpackSize) && Intrinsics.areEqual(this.tilepackSize, artifactSize.tilepackSize) && this.totalSize == artifactSize.totalSize && this.bundleSize == artifactSize.bundleSize;
    }

    public final long getBundleSize() {
        return this.bundleSize;
    }

    public final Long getMappackSize() {
        return this.mappackSize;
    }

    public final Long getNavpackSize() {
        return this.navpackSize;
    }

    public final Long getTilepackSize() {
        return this.tilepackSize;
    }

    public final long getTotalSize() {
        return this.totalSize;
    }

    public int hashCode() {
        Long l2 = this.mappackSize;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.navpackSize;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.tilepackSize;
        return Long.hashCode(this.bundleSize) + F$$ExternalSyntheticOutline1.m((iHashCode2 + (l4 != null ? l4.hashCode() : 0)) * 31, 31, this.totalSize);
    }

    public String toString() {
        Long l2 = this.mappackSize;
        Long l3 = this.navpackSize;
        Long l4 = this.tilepackSize;
        long j2 = this.totalSize;
        long j3 = this.bundleSize;
        StringBuilder sb = new StringBuilder("ArtifactSize(mappackSize=");
        sb.append(l2);
        sb.append(", navpackSize=");
        sb.append(l3);
        sb.append(", tilepackSize=");
        sb.append(l4);
        sb.append(", totalSize=");
        sb.append(j2);
        return F$$ExternalSyntheticOutline2.m(j3, ", bundleSize=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
