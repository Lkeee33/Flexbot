package com.amazon.geospatial.offline.cellbased;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.geospatial.offline.OfflineRegionState;
import com.amazon.geospatial.offline.cellbased.cellmodels.Cell;
import com.amazon.geospatial.offline.visualtile.Source;
import com.amazon.location.model.geofence.LatLngBounds;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CellBasedMapMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\t\u00100\u001a\u00020\u0013HÆ\u0003Js\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u000eHÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00067"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/CellBasedMapMetadata;", "", "regionId", "", "regionName", "source", "Lcom/amazon/geospatial/offline/visualtile/Source;", "bounds", "Lcom/amazon/location/model/geofence/LatLngBounds;", "cellIds", "", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "buildVersion", "zLevel", "", "navpackFormatVersion", MetricsConfigurationConstants.SIZE_KEY, "", "state", "Lcom/amazon/geospatial/offline/OfflineRegionState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/visualtile/Source;Lcom/amazon/location/model/geofence/LatLngBounds;Ljava/util/List;Ljava/lang/String;IIJLcom/amazon/geospatial/offline/OfflineRegionState;)V", "getRegionId", "()Ljava/lang/String;", "getRegionName", "getSource", "()Lcom/amazon/geospatial/offline/visualtile/Source;", "getBounds", "()Lcom/amazon/location/model/geofence/LatLngBounds;", "getCellIds", "()Ljava/util/List;", "getBuildVersion", "getZLevel", "()I", "getNavpackFormatVersion", "getSize", "()J", "getState", "()Lcom/amazon/geospatial/offline/OfflineRegionState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellBasedMapMetadata {
    private final LatLngBounds bounds;
    private final String buildVersion;
    private final List<Cell> cellIds;
    private final int navpackFormatVersion;
    private final String regionId;
    private final String regionName;
    private final long size;
    private final Source source;
    private final OfflineRegionState state;
    private final int zLevel;

    public CellBasedMapMetadata(String regionId, String regionName, Source source, LatLngBounds bounds, List<Cell> cellIds, String buildVersion, int i2, int i3, long j2, OfflineRegionState state) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(cellIds, "cellIds");
        Intrinsics.checkNotNullParameter(buildVersion, "buildVersion");
        Intrinsics.checkNotNullParameter(state, "state");
        this.regionId = regionId;
        this.regionName = regionName;
        this.source = source;
        this.bounds = bounds;
        this.cellIds = cellIds;
        this.buildVersion = buildVersion;
        this.zLevel = i2;
        this.navpackFormatVersion = i3;
        this.size = j2;
        this.state = state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CellBasedMapMetadata copy$default(CellBasedMapMetadata cellBasedMapMetadata, String str, String str2, Source source, LatLngBounds latLngBounds, List list, String str3, int i2, int i3, long j2, OfflineRegionState offlineRegionState, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = cellBasedMapMetadata.regionId;
        }
        if ((i4 & 2) != 0) {
            str2 = cellBasedMapMetadata.regionName;
        }
        if ((i4 & 4) != 0) {
            source = cellBasedMapMetadata.source;
        }
        if ((i4 & 8) != 0) {
            latLngBounds = cellBasedMapMetadata.bounds;
        }
        if ((i4 & 16) != 0) {
            list = cellBasedMapMetadata.cellIds;
        }
        if ((i4 & 32) != 0) {
            str3 = cellBasedMapMetadata.buildVersion;
        }
        if ((i4 & 64) != 0) {
            i2 = cellBasedMapMetadata.zLevel;
        }
        if ((i4 & 128) != 0) {
            i3 = cellBasedMapMetadata.navpackFormatVersion;
        }
        if ((i4 & 256) != 0) {
            j2 = cellBasedMapMetadata.size;
        }
        if ((i4 & 512) != 0) {
            offlineRegionState = cellBasedMapMetadata.state;
        }
        OfflineRegionState offlineRegionState2 = offlineRegionState;
        long j3 = j2;
        int i5 = i2;
        int i6 = i3;
        List list2 = list;
        String str4 = str3;
        return cellBasedMapMetadata.copy(str, str2, source, latLngBounds, list2, str4, i5, i6, j3, offlineRegionState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final OfflineRegionState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Source getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LatLngBounds getBounds() {
        return this.bounds;
    }

    public final List<Cell> component5() {
        return this.cellIds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBuildVersion() {
        return this.buildVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getZLevel() {
        return this.zLevel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getNavpackFormatVersion() {
        return this.navpackFormatVersion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final CellBasedMapMetadata copy(String regionId, String regionName, Source source, LatLngBounds bounds, List<Cell> cellIds, String buildVersion, int zLevel, int navpackFormatVersion, long size, OfflineRegionState state) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(cellIds, "cellIds");
        Intrinsics.checkNotNullParameter(buildVersion, "buildVersion");
        Intrinsics.checkNotNullParameter(state, "state");
        return new CellBasedMapMetadata(regionId, regionName, source, bounds, cellIds, buildVersion, zLevel, navpackFormatVersion, size, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellBasedMapMetadata)) {
            return false;
        }
        CellBasedMapMetadata cellBasedMapMetadata = (CellBasedMapMetadata) other;
        return Intrinsics.areEqual(this.regionId, cellBasedMapMetadata.regionId) && Intrinsics.areEqual(this.regionName, cellBasedMapMetadata.regionName) && this.source == cellBasedMapMetadata.source && Intrinsics.areEqual(this.bounds, cellBasedMapMetadata.bounds) && Intrinsics.areEqual(this.cellIds, cellBasedMapMetadata.cellIds) && Intrinsics.areEqual(this.buildVersion, cellBasedMapMetadata.buildVersion) && this.zLevel == cellBasedMapMetadata.zLevel && this.navpackFormatVersion == cellBasedMapMetadata.navpackFormatVersion && this.size == cellBasedMapMetadata.size && this.state == cellBasedMapMetadata.state;
    }

    public final LatLngBounds getBounds() {
        return this.bounds;
    }

    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final List<Cell> getCellIds() {
        return this.cellIds;
    }

    public final int getNavpackFormatVersion() {
        return this.navpackFormatVersion;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public final long getSize() {
        return this.size;
    }

    public final Source getSource() {
        return this.source;
    }

    public final OfflineRegionState getState() {
        return this.state;
    }

    public final int getZLevel() {
        return this.zLevel;
    }

    public int hashCode() {
        return this.state.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.navpackFormatVersion, F$$ExternalSyntheticOutline0.m(this.zLevel, c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.bounds.hashCode() + ((this.source.hashCode() + c$$ExternalSyntheticOutline0.m(this.regionId.hashCode() * 31, 31, this.regionName)) * 31)) * 31, 31, this.cellIds), 31, this.buildVersion), 31), 31), 31, this.size);
    }

    public String toString() {
        String str = this.regionId;
        String str2 = this.regionName;
        Source source = this.source;
        LatLngBounds latLngBounds = this.bounds;
        List<Cell> list = this.cellIds;
        String str3 = this.buildVersion;
        int i2 = this.zLevel;
        int i3 = this.navpackFormatVersion;
        long j2 = this.size;
        OfflineRegionState offlineRegionState = this.state;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CellBasedMapMetadata(regionId=", str, ", regionName=", str2, ", source=");
        sbM.append(source);
        sbM.append(", bounds=");
        sbM.append(latLngBounds);
        sbM.append(", cellIds=");
        LinearGradient$$ExternalSyntheticOutline0.m(", buildVersion=", str3, ", zLevel=", sbM, list);
        MetricSchema$$ExternalSyntheticOutline1.m(i2, i3, ", navpackFormatVersion=", ", size=", sbM);
        sbM.append(j2);
        sbM.append(", state=");
        sbM.append(offlineRegionState);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
