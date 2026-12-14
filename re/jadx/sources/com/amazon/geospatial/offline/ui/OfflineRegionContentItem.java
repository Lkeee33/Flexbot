package com.amazon.geospatial.offline.ui;

import com.amazon.geospatial.module.GeospatialModule;
import com.amazon.geospatial.offline.OfflineRegion;
import com.amazon.geospatial.offline.OfflineRegionExtentionsKt;
import com.amazon.location.interfaces.provider.LocationProvider;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: OfflineRegionContentItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 62\u00020\u0001:\u00016B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0001H\u0096\u0082\u0004J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u001fH\u0016J\u0006\u0010$\u001a\u00020\u001dJ\u0006\u0010%\u001a\u00020\u001dJ\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u001dJ\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010*\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0005J\u0016\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005J\u0016\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\tJ\b\u00104\u001a\u00020\u001fH\u0002J\u0010\u00105\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/amazon/geospatial/offline/ui/OfflineRegionContentItem;", "Lcom/amazon/geospatial/offline/ui/OfflineRegionAdapterItem;", "region", "Lcom/amazon/geospatial/offline/OfflineRegion;", "sortIndex", "", ExecutionEventDaoConstants.COLUMN_LOCATION_PROVIDER, "Lcom/amazon/location/interfaces/provider/LocationProvider;", "showNearbyRegions", "", "<init>", "(Lcom/amazon/geospatial/offline/OfflineRegion;ILcom/amazon/location/interfaces/provider/LocationProvider;Z)V", "getRegion", "()Lcom/amazon/geospatial/offline/OfflineRegion;", "setRegion", "(Lcom/amazon/geospatial/offline/OfflineRegion;)V", "getSortIndex", "()I", "getLocationProvider", "()Lcom/amazon/location/interfaces/provider/LocationProvider;", "state", "Lcom/amazon/geospatial/offline/ui/OfflineRegionStateEnum;", "getState", "()Lcom/amazon/geospatial/offline/ui/OfflineRegionStateEnum;", "setState", "(Lcom/amazon/geospatial/offline/ui/OfflineRegionStateEnum;)V", "isTransientState", "percentageProgress", "cellProgress", "", "sectionOrder", "Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderSectionOrderEnum;", "compareTo", "other", "getAdapterItemType", "getSectionOrder", "getRegionName", "getRegionId", "getRegionSize", "", "getProgress", "getCellProgress", "setRegionState", "", "setProgress", "percentage", "setCellProgress", "totalCells", "downloadedCells", "updateItem", "item", "isTransient", "calculateSectionOrder", "isCurrentLocationInRegion", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OfflineRegionContentItem extends OfflineRegionAdapterItem {
    private static final int PERCENTAGE_MULTIPLIER = 100;
    private String cellProgress;
    private boolean isTransientState;
    private final LocationProvider locationProvider;
    private int percentageProgress;
    private OfflineRegion region;
    private OfflineRegionHeaderSectionOrderEnum sectionOrder;
    private final boolean showNearbyRegions;
    private final int sortIndex;
    private OfflineRegionStateEnum state;

    public OfflineRegionContentItem(OfflineRegion region, int i2, LocationProvider locationProvider, boolean z2) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.region = region;
        this.sortIndex = i2;
        this.locationProvider = locationProvider;
        this.showNearbyRegions = z2;
        this.state = OfflineRegionStateEnum.INSTANCE.fromRegionState(region.getState());
        this.cellProgress = "";
        this.sectionOrder = calculateSectionOrder();
    }

    public /* synthetic */ OfflineRegionContentItem(OfflineRegion offlineRegion, int i2, LocationProvider locationProvider, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(offlineRegion, i2, (i3 & 4) != 0 ? GeospatialModule.INSTANCE.getLocationProvider() : locationProvider, (i3 & 8) != 0 ? false : z2);
    }

    private final OfflineRegionHeaderSectionOrderEnum calculateSectionOrder() {
        OfflineRegionHeaderSectionOrderEnum offlineRegionHeaderSectionOrderEnumFromRegionStateEnum = OfflineRegionHeaderSectionOrderEnum.INSTANCE.fromRegionStateEnum(this.state);
        return (isCurrentLocationInRegion(this.region) && offlineRegionHeaderSectionOrderEnumFromRegionStateEnum == OfflineRegionHeaderSectionOrderEnum.NOT_DOWNLOADED && this.showNearbyRegions) ? OfflineRegionHeaderSectionOrderEnum.RECOMMENDED : offlineRegionHeaderSectionOrderEnumFromRegionStateEnum;
    }

    private final boolean isCurrentLocationInRegion(OfflineRegion region) {
        Location location$default;
        LocationProvider locationProvider = this.locationProvider;
        if (locationProvider == null || (location$default = LocationProvider.getLocation$default(locationProvider, null, 1, null)) == null) {
            return false;
        }
        return region.getBoundingBox().contains(location$default);
    }

    @Override // java.lang.Comparable
    public int compareTo(OfflineRegionAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.sectionOrder.compareTo(other.getSectionOrder()) > 0) {
            return 1;
        }
        if (this.sectionOrder.compareTo(other.getSectionOrder()) < 0) {
            return -1;
        }
        if (getAdapterItemType() != other.getAdapterItemType()) {
            return 1;
        }
        OfflineRegionContentItem offlineRegionContentItem = (OfflineRegionContentItem) other;
        boolean zAreEqual = Intrinsics.areEqual(this.region.getRegionId(), OfflineRegionExtentionsKt.ITINERARY_REGION_ID);
        boolean zAreEqual2 = Intrinsics.areEqual(offlineRegionContentItem.region.getRegionId(), OfflineRegionExtentionsKt.ITINERARY_REGION_ID);
        if (zAreEqual && !zAreEqual2) {
            return -1;
        }
        if (zAreEqual || !zAreEqual2) {
            return Intrinsics.compare(this.sortIndex, offlineRegionContentItem.sortIndex);
        }
        return 1;
    }

    @Override // com.amazon.geospatial.offline.ui.OfflineRegionAdapterItem
    public int getAdapterItemType() {
        return 1;
    }

    public final String getCellProgress() {
        return this.cellProgress;
    }

    public final LocationProvider getLocationProvider() {
        return this.locationProvider;
    }

    /* JADX INFO: renamed from: getProgress, reason: from getter */
    public final int getPercentageProgress() {
        return this.percentageProgress;
    }

    public final OfflineRegion getRegion() {
        return this.region;
    }

    public final String getRegionId() {
        return this.region.getRegionId();
    }

    public final String getRegionName() {
        return OfflineRegionExtentionsKt.nameAsString(this.region);
    }

    public final long getRegionSize() {
        return this.region.getSize();
    }

    @Override // com.amazon.geospatial.offline.ui.OfflineRegionAdapterItem
    public OfflineRegionHeaderSectionOrderEnum getSectionOrder() {
        return this.sectionOrder;
    }

    public final int getSortIndex() {
        return this.sortIndex;
    }

    public final OfflineRegionStateEnum getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: isTransientState, reason: from getter */
    public final boolean getIsTransientState() {
        return this.isTransientState;
    }

    public final void setCellProgress(int totalCells, int downloadedCells) {
        this.cellProgress = totalCells > 0 ? String.valueOf((downloadedCells * 100) / totalCells) : WebrtcBuildVersion.maint_version;
        if (totalCells == downloadedCells) {
            this.state = OfflineRegionStateEnum.PROCESSING;
        } else {
            this.state = OfflineRegionStateEnum.IN_PROGRESS;
        }
    }

    public final void setProgress(int percentage) {
        this.percentageProgress = percentage;
        this.state = OfflineRegionStateEnum.IN_PROGRESS;
    }

    public final void setRegion(OfflineRegion offlineRegion) {
        Intrinsics.checkNotNullParameter(offlineRegion, "<set-?>");
        this.region = offlineRegion;
    }

    public final void setRegionState(OfflineRegionStateEnum state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.isTransientState = state == OfflineRegionStateEnum.DELETING;
    }

    public final void setState(OfflineRegionStateEnum offlineRegionStateEnum) {
        Intrinsics.checkNotNullParameter(offlineRegionStateEnum, "<set-?>");
        this.state = offlineRegionStateEnum;
    }

    public final void updateItem(OfflineRegionContentItem item, boolean isTransient) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.region = item.region;
        this.state = item.state;
        this.isTransientState = isTransient;
        this.sectionOrder = item.sectionOrder;
    }
}
