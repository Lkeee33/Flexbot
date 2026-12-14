package com.amazon.geospatial.offline;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.V$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineRegion.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0000HÆ\u0003Js\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0000HÆ\u0001J\u0006\u00100\u001a\u000201J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0083\u0004J\n\u00106\u001a\u000201HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000201R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006="}, d2 = {"Lcom/amazon/geospatial/offline/OfflineRegion;", "Landroid/os/Parcelable;", "regionId", "", "regionName", "", "boundingBox", "Lcom/amazon/geospatial/offline/RegionBoundingBox;", MetricsConfigurationConstants.SIZE_KEY, "", "state", "Lcom/amazon/geospatial/offline/OfflineRegionState;", "styles", "Lcom/amazon/geospatial/offline/OfflineStyle;", "versions", "Lcom/amazon/geospatial/offline/OfflineRegionVersion;", "downloadData", "Lcom/amazon/geospatial/offline/DownloadData;", "remoteRegion", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/geospatial/offline/RegionBoundingBox;JLcom/amazon/geospatial/offline/OfflineRegionState;Ljava/util/List;Lcom/amazon/geospatial/offline/OfflineRegionVersion;Lcom/amazon/geospatial/offline/DownloadData;Lcom/amazon/geospatial/offline/OfflineRegion;)V", "getRegionId", "()Ljava/lang/String;", "getRegionName", "()Ljava/util/List;", "getBoundingBox", "()Lcom/amazon/geospatial/offline/RegionBoundingBox;", "getSize", "()J", "getState", "()Lcom/amazon/geospatial/offline/OfflineRegionState;", "getStyles", "getVersions", "()Lcom/amazon/geospatial/offline/OfflineRegionVersion;", "getDownloadData", "()Lcom/amazon/geospatial/offline/DownloadData;", "getRemoteRegion", "()Lcom/amazon/geospatial/offline/OfflineRegion;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfflineRegion implements Parcelable {
    public static final Parcelable.Creator<OfflineRegion> CREATOR = new Creator();
    private final RegionBoundingBox boundingBox;
    private final DownloadData downloadData;
    private final String regionId;
    private final List<String> regionName;
    private final OfflineRegion remoteRegion;
    private final long size;
    private final OfflineRegionState state;
    private final List<OfflineStyle> styles;
    private final OfflineRegionVersion versions;

    /* JADX INFO: compiled from: OfflineRegion.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfflineRegion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfflineRegion createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            RegionBoundingBox regionBoundingBoxCreateFromParcel = RegionBoundingBox.CREATOR.createFromParcel(parcel);
            long j2 = parcel.readLong();
            OfflineRegionState offlineRegionStateValueOf = OfflineRegionState.valueOf(parcel.readString());
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(OfflineStyle.CREATOR, parcel, arrayList, iM, 1);
            }
            return new OfflineRegion(string, arrayListCreateStringArrayList, regionBoundingBoxCreateFromParcel, j2, offlineRegionStateValueOf, arrayList, OfflineRegionVersion.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : DownloadData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? OfflineRegion.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfflineRegion[] newArray(int i2) {
            return new OfflineRegion[i2];
        }
    }

    public OfflineRegion(String regionId, List<String> regionName, RegionBoundingBox boundingBox, long j2, OfflineRegionState state, List<OfflineStyle> styles, OfflineRegionVersion versions, DownloadData downloadData, OfflineRegion offlineRegion) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(versions, "versions");
        this.regionId = regionId;
        this.regionName = regionName;
        this.boundingBox = boundingBox;
        this.size = j2;
        this.state = state;
        this.styles = styles;
        this.versions = versions;
        this.downloadData = downloadData;
        this.remoteRegion = offlineRegion;
    }

    public /* synthetic */ OfflineRegion(String str, List list, RegionBoundingBox regionBoundingBox, long j2, OfflineRegionState offlineRegionState, List list2, OfflineRegionVersion offlineRegionVersion, DownloadData downloadData, OfflineRegion offlineRegion, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, regionBoundingBox, j2, offlineRegionState, list2, offlineRegionVersion, (i2 & 128) != 0 ? null : downloadData, (i2 & 256) != 0 ? null : offlineRegion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfflineRegion copy$default(OfflineRegion offlineRegion, String str, List list, RegionBoundingBox regionBoundingBox, long j2, OfflineRegionState offlineRegionState, List list2, OfflineRegionVersion offlineRegionVersion, DownloadData downloadData, OfflineRegion offlineRegion2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offlineRegion.regionId;
        }
        if ((i2 & 2) != 0) {
            list = offlineRegion.regionName;
        }
        if ((i2 & 4) != 0) {
            regionBoundingBox = offlineRegion.boundingBox;
        }
        if ((i2 & 8) != 0) {
            j2 = offlineRegion.size;
        }
        if ((i2 & 16) != 0) {
            offlineRegionState = offlineRegion.state;
        }
        if ((i2 & 32) != 0) {
            list2 = offlineRegion.styles;
        }
        if ((i2 & 64) != 0) {
            offlineRegionVersion = offlineRegion.versions;
        }
        if ((i2 & 128) != 0) {
            downloadData = offlineRegion.downloadData;
        }
        if ((i2 & 256) != 0) {
            offlineRegion2 = offlineRegion.remoteRegion;
        }
        OfflineRegion offlineRegion3 = offlineRegion2;
        OfflineRegionVersion offlineRegionVersion2 = offlineRegionVersion;
        OfflineRegionState offlineRegionState2 = offlineRegionState;
        long j3 = j2;
        RegionBoundingBox regionBoundingBox2 = regionBoundingBox;
        return offlineRegion.copy(str, list, regionBoundingBox2, j3, offlineRegionState2, list2, offlineRegionVersion2, downloadData, offlineRegion3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    public final List<String> component2() {
        return this.regionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RegionBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfflineRegionState getState() {
        return this.state;
    }

    public final List<OfflineStyle> component6() {
        return this.styles;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OfflineRegionVersion getVersions() {
        return this.versions;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DownloadData getDownloadData() {
        return this.downloadData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OfflineRegion getRemoteRegion() {
        return this.remoteRegion;
    }

    public final OfflineRegion copy(String regionId, List<String> regionName, RegionBoundingBox boundingBox, long size, OfflineRegionState state, List<OfflineStyle> styles, OfflineRegionVersion versions, DownloadData downloadData, OfflineRegion remoteRegion) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(versions, "versions");
        return new OfflineRegion(regionId, regionName, boundingBox, size, state, styles, versions, downloadData, remoteRegion);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineRegion)) {
            return false;
        }
        OfflineRegion offlineRegion = (OfflineRegion) other;
        return Intrinsics.areEqual(this.regionId, offlineRegion.regionId) && Intrinsics.areEqual(this.regionName, offlineRegion.regionName) && Intrinsics.areEqual(this.boundingBox, offlineRegion.boundingBox) && this.size == offlineRegion.size && this.state == offlineRegion.state && Intrinsics.areEqual(this.styles, offlineRegion.styles) && Intrinsics.areEqual(this.versions, offlineRegion.versions) && Intrinsics.areEqual(this.downloadData, offlineRegion.downloadData) && Intrinsics.areEqual(this.remoteRegion, offlineRegion.remoteRegion);
    }

    public final RegionBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final DownloadData getDownloadData() {
        return this.downloadData;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final List<String> getRegionName() {
        return this.regionName;
    }

    public final OfflineRegion getRemoteRegion() {
        return this.remoteRegion;
    }

    public final long getSize() {
        return this.size;
    }

    public final OfflineRegionState getState() {
        return this.state;
    }

    public final List<OfflineStyle> getStyles() {
        return this.styles;
    }

    public final OfflineRegionVersion getVersions() {
        return this.versions;
    }

    public int hashCode() {
        int iHashCode = (this.versions.hashCode() + B$$ExternalSyntheticOutline0.m((this.state.hashCode() + F$$ExternalSyntheticOutline1.m((this.boundingBox.hashCode() + B$$ExternalSyntheticOutline0.m(this.regionId.hashCode() * 31, 31, this.regionName)) * 31, 31, this.size)) * 31, 31, this.styles)) * 31;
        DownloadData downloadData = this.downloadData;
        int iHashCode2 = (iHashCode + (downloadData == null ? 0 : downloadData.hashCode())) * 31;
        OfflineRegion offlineRegion = this.remoteRegion;
        return iHashCode2 + (offlineRegion != null ? offlineRegion.hashCode() : 0);
    }

    public String toString() {
        String str = this.regionId;
        List<String> list = this.regionName;
        RegionBoundingBox regionBoundingBox = this.boundingBox;
        long j2 = this.size;
        OfflineRegionState offlineRegionState = this.state;
        List<OfflineStyle> list2 = this.styles;
        OfflineRegionVersion offlineRegionVersion = this.versions;
        DownloadData downloadData = this.downloadData;
        OfflineRegion offlineRegion = this.remoteRegion;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("OfflineRegion(regionId=", str, ", regionName=", ", boundingBox=", list);
        sbM.append(regionBoundingBox);
        sbM.append(", size=");
        sbM.append(j2);
        sbM.append(", state=");
        sbM.append(offlineRegionState);
        sbM.append(", styles=");
        sbM.append(list2);
        sbM.append(", versions=");
        sbM.append(offlineRegionVersion);
        sbM.append(", downloadData=");
        sbM.append(downloadData);
        sbM.append(", remoteRegion=");
        sbM.append(offlineRegion);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.regionId);
        dest.writeStringList(this.regionName);
        this.boundingBox.writeToParcel(dest, flags);
        dest.writeLong(this.size);
        dest.writeString(this.state.name());
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.styles, dest);
        while (itM.hasNext()) {
            ((OfflineStyle) itM.next()).writeToParcel(dest, flags);
        }
        this.versions.writeToParcel(dest, flags);
        DownloadData downloadData = this.downloadData;
        if (downloadData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            downloadData.writeToParcel(dest, flags);
        }
        OfflineRegion offlineRegion = this.remoteRegion;
        if (offlineRegion == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            offlineRegion.writeToParcel(dest, flags);
        }
    }
}
