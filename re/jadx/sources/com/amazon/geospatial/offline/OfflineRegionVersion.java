package com.amazon.geospatial.offline;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineRegion.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006("}, d2 = {"Lcom/amazon/geospatial/offline/OfflineRegionVersion;", "Landroid/os/Parcelable;", "releaseId", "", "lastUpdated", "", "tilePackEtag", "routingPackEtag", "tilePackBuildVersion", "routingPackBuildVersion", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReleaseId", "()Ljava/lang/String;", "getLastUpdated", "()J", "getTilePackEtag", "getRoutingPackEtag", "getTilePackBuildVersion", "getRoutingPackBuildVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfflineRegionVersion implements Parcelable {
    public static final Parcelable.Creator<OfflineRegionVersion> CREATOR = new Creator();
    private final long lastUpdated;
    private final String releaseId;
    private final String routingPackBuildVersion;
    private final String routingPackEtag;
    private final String tilePackBuildVersion;
    private final String tilePackEtag;

    /* JADX INFO: compiled from: OfflineRegion.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfflineRegionVersion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfflineRegionVersion createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OfflineRegionVersion(parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfflineRegionVersion[] newArray(int i2) {
            return new OfflineRegionVersion[i2];
        }
    }

    public OfflineRegionVersion(String releaseId, long j2, String tilePackEtag, String routingPackEtag, String tilePackBuildVersion, String routingPackBuildVersion) {
        Intrinsics.checkNotNullParameter(releaseId, "releaseId");
        Intrinsics.checkNotNullParameter(tilePackEtag, "tilePackEtag");
        Intrinsics.checkNotNullParameter(routingPackEtag, "routingPackEtag");
        Intrinsics.checkNotNullParameter(tilePackBuildVersion, "tilePackBuildVersion");
        Intrinsics.checkNotNullParameter(routingPackBuildVersion, "routingPackBuildVersion");
        this.releaseId = releaseId;
        this.lastUpdated = j2;
        this.tilePackEtag = tilePackEtag;
        this.routingPackEtag = routingPackEtag;
        this.tilePackBuildVersion = tilePackBuildVersion;
        this.routingPackBuildVersion = routingPackBuildVersion;
    }

    public static /* synthetic */ OfflineRegionVersion copy$default(OfflineRegionVersion offlineRegionVersion, String str, long j2, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offlineRegionVersion.releaseId;
        }
        if ((i2 & 2) != 0) {
            j2 = offlineRegionVersion.lastUpdated;
        }
        if ((i2 & 4) != 0) {
            str2 = offlineRegionVersion.tilePackEtag;
        }
        if ((i2 & 8) != 0) {
            str3 = offlineRegionVersion.routingPackEtag;
        }
        if ((i2 & 16) != 0) {
            str4 = offlineRegionVersion.tilePackBuildVersion;
        }
        if ((i2 & 32) != 0) {
            str5 = offlineRegionVersion.routingPackBuildVersion;
        }
        return offlineRegionVersion.copy(str, j2, str2, str3, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReleaseId() {
        return this.releaseId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getLastUpdated() {
        return this.lastUpdated;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTilePackEtag() {
        return this.tilePackEtag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRoutingPackEtag() {
        return this.routingPackEtag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTilePackBuildVersion() {
        return this.tilePackBuildVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRoutingPackBuildVersion() {
        return this.routingPackBuildVersion;
    }

    public final OfflineRegionVersion copy(String releaseId, long lastUpdated, String tilePackEtag, String routingPackEtag, String tilePackBuildVersion, String routingPackBuildVersion) {
        Intrinsics.checkNotNullParameter(releaseId, "releaseId");
        Intrinsics.checkNotNullParameter(tilePackEtag, "tilePackEtag");
        Intrinsics.checkNotNullParameter(routingPackEtag, "routingPackEtag");
        Intrinsics.checkNotNullParameter(tilePackBuildVersion, "tilePackBuildVersion");
        Intrinsics.checkNotNullParameter(routingPackBuildVersion, "routingPackBuildVersion");
        return new OfflineRegionVersion(releaseId, lastUpdated, tilePackEtag, routingPackEtag, tilePackBuildVersion, routingPackBuildVersion);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineRegionVersion)) {
            return false;
        }
        OfflineRegionVersion offlineRegionVersion = (OfflineRegionVersion) other;
        return Intrinsics.areEqual(this.releaseId, offlineRegionVersion.releaseId) && this.lastUpdated == offlineRegionVersion.lastUpdated && Intrinsics.areEqual(this.tilePackEtag, offlineRegionVersion.tilePackEtag) && Intrinsics.areEqual(this.routingPackEtag, offlineRegionVersion.routingPackEtag) && Intrinsics.areEqual(this.tilePackBuildVersion, offlineRegionVersion.tilePackBuildVersion) && Intrinsics.areEqual(this.routingPackBuildVersion, offlineRegionVersion.routingPackBuildVersion);
    }

    public final long getLastUpdated() {
        return this.lastUpdated;
    }

    public final String getReleaseId() {
        return this.releaseId;
    }

    public final String getRoutingPackBuildVersion() {
        return this.routingPackBuildVersion;
    }

    public final String getRoutingPackEtag() {
        return this.routingPackEtag;
    }

    public final String getTilePackBuildVersion() {
        return this.tilePackBuildVersion;
    }

    public final String getTilePackEtag() {
        return this.tilePackEtag;
    }

    public int hashCode() {
        return this.routingPackBuildVersion.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(this.releaseId.hashCode() * 31, 31, this.lastUpdated), 31, this.tilePackEtag), 31, this.routingPackEtag), 31, this.tilePackBuildVersion);
    }

    public String toString() {
        String str = this.releaseId;
        long j2 = this.lastUpdated;
        String str2 = this.tilePackEtag;
        String str3 = this.routingPackEtag;
        String str4 = this.tilePackBuildVersion;
        String str5 = this.routingPackBuildVersion;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "OfflineRegionVersion(releaseId=", str, ", lastUpdated=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", tilePackEtag=", str2, ", routingPackEtag=", str3);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", tilePackBuildVersion=", str4, ", routingPackBuildVersion=", str5);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.releaseId);
        dest.writeLong(this.lastUpdated);
        dest.writeString(this.tilePackEtag);
        dest.writeString(this.routingPackEtag);
        dest.writeString(this.tilePackBuildVersion);
        dest.writeString(this.routingPackBuildVersion);
    }
}
