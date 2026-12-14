package com.amazon.geospatial.poi;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiTravelData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/poi/PoiTravelData;", "", "pointOfInterestInfo", "Lcom/amazon/geospatial/poi/PointOfInterestInfo;", "travelDetails", "Lcom/amazon/geospatial/poi/PoiTravelDetails;", "<init>", "(Lcom/amazon/geospatial/poi/PointOfInterestInfo;Lcom/amazon/geospatial/poi/PoiTravelDetails;)V", "getPointOfInterestInfo", "()Lcom/amazon/geospatial/poi/PointOfInterestInfo;", "getTravelDetails", "()Lcom/amazon/geospatial/poi/PoiTravelDetails;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiTravelData {
    private final PointOfInterestInfo pointOfInterestInfo;
    private final PoiTravelDetails travelDetails;

    public PoiTravelData(PointOfInterestInfo pointOfInterestInfo, PoiTravelDetails poiTravelDetails) {
        Intrinsics.checkNotNullParameter(pointOfInterestInfo, "pointOfInterestInfo");
        this.pointOfInterestInfo = pointOfInterestInfo;
        this.travelDetails = poiTravelDetails;
    }

    public static /* synthetic */ PoiTravelData copy$default(PoiTravelData poiTravelData, PointOfInterestInfo pointOfInterestInfo, PoiTravelDetails poiTravelDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pointOfInterestInfo = poiTravelData.pointOfInterestInfo;
        }
        if ((i2 & 2) != 0) {
            poiTravelDetails = poiTravelData.travelDetails;
        }
        return poiTravelData.copy(pointOfInterestInfo, poiTravelDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PointOfInterestInfo getPointOfInterestInfo() {
        return this.pointOfInterestInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PoiTravelDetails getTravelDetails() {
        return this.travelDetails;
    }

    public final PoiTravelData copy(PointOfInterestInfo pointOfInterestInfo, PoiTravelDetails travelDetails) {
        Intrinsics.checkNotNullParameter(pointOfInterestInfo, "pointOfInterestInfo");
        return new PoiTravelData(pointOfInterestInfo, travelDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiTravelData)) {
            return false;
        }
        PoiTravelData poiTravelData = (PoiTravelData) other;
        return Intrinsics.areEqual(this.pointOfInterestInfo, poiTravelData.pointOfInterestInfo) && Intrinsics.areEqual(this.travelDetails, poiTravelData.travelDetails);
    }

    public final PointOfInterestInfo getPointOfInterestInfo() {
        return this.pointOfInterestInfo;
    }

    public final PoiTravelDetails getTravelDetails() {
        return this.travelDetails;
    }

    public int hashCode() {
        int iHashCode = this.pointOfInterestInfo.hashCode() * 31;
        PoiTravelDetails poiTravelDetails = this.travelDetails;
        return iHashCode + (poiTravelDetails == null ? 0 : poiTravelDetails.hashCode());
    }

    public String toString() {
        return "PoiTravelData(pointOfInterestInfo=" + this.pointOfInterestInfo + ", travelDetails=" + this.travelDetails + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
