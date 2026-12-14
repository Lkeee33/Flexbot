package com.amazon.rabbit.android.map.brics;

import com.amazon.geospatial.poi.PoiAddress;
import com.amazon.geospatial.poi.PointOfInterestInfo;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: POIEvent.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/POIEvent;", "", "poiEvent", "Lcom/amazon/rabbit/android/map/brics/POIActionEvent;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/geospatial/poi/PoiAddress;", "poiInfo", "Lcom/amazon/geospatial/poi/PointOfInterestInfo;", "<init>", "(Lcom/amazon/rabbit/android/map/brics/POIActionEvent;Lcom/amazon/geospatial/poi/PoiAddress;Lcom/amazon/geospatial/poi/PointOfInterestInfo;)V", "getPoiEvent", "()Lcom/amazon/rabbit/android/map/brics/POIActionEvent;", "getAddress", "()Lcom/amazon/geospatial/poi/PoiAddress;", "getPoiInfo", "()Lcom/amazon/geospatial/poi/PointOfInterestInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class POIEvent {
    private final PoiAddress address;
    private final POIActionEvent poiEvent;
    private final PointOfInterestInfo poiInfo;

    public POIEvent(POIActionEvent poiEvent, PoiAddress poiAddress, PointOfInterestInfo pointOfInterestInfo) {
        Intrinsics.checkNotNullParameter(poiEvent, "poiEvent");
        this.poiEvent = poiEvent;
        this.address = poiAddress;
        this.poiInfo = pointOfInterestInfo;
    }

    public static /* synthetic */ POIEvent copy$default(POIEvent pOIEvent, POIActionEvent pOIActionEvent, PoiAddress poiAddress, PointOfInterestInfo pointOfInterestInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pOIActionEvent = pOIEvent.poiEvent;
        }
        if ((i2 & 2) != 0) {
            poiAddress = pOIEvent.address;
        }
        if ((i2 & 4) != 0) {
            pointOfInterestInfo = pOIEvent.poiInfo;
        }
        return pOIEvent.copy(pOIActionEvent, poiAddress, pointOfInterestInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final POIActionEvent getPoiEvent() {
        return this.poiEvent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PoiAddress getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PointOfInterestInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final POIEvent copy(POIActionEvent poiEvent, PoiAddress address, PointOfInterestInfo poiInfo) {
        Intrinsics.checkNotNullParameter(poiEvent, "poiEvent");
        return new POIEvent(poiEvent, address, poiInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof POIEvent)) {
            return false;
        }
        POIEvent pOIEvent = (POIEvent) other;
        return this.poiEvent == pOIEvent.poiEvent && Intrinsics.areEqual(this.address, pOIEvent.address) && Intrinsics.areEqual(this.poiInfo, pOIEvent.poiInfo);
    }

    public final PoiAddress getAddress() {
        return this.address;
    }

    public final POIActionEvent getPoiEvent() {
        return this.poiEvent;
    }

    public final PointOfInterestInfo getPoiInfo() {
        return this.poiInfo;
    }

    public int hashCode() {
        int iHashCode = this.poiEvent.hashCode() * 31;
        PoiAddress poiAddress = this.address;
        int iHashCode2 = (iHashCode + (poiAddress == null ? 0 : poiAddress.hashCode())) * 31;
        PointOfInterestInfo pointOfInterestInfo = this.poiInfo;
        return iHashCode2 + (pointOfInterestInfo != null ? pointOfInterestInfo.hashCode() : 0);
    }

    public String toString() {
        return "POIEvent(poiEvent=" + this.poiEvent + ", address=" + this.address + ", poiInfo=" + this.poiInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
