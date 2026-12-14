package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RouteRequestPosition {
    final String mAddressId;
    final String mAddressString;
    final boolean mIsEligiblePlannedParking;
    final GPSLocation mLocation;
    final RouteRequestPositionMetadata mMetadata;
    final ECCompositeGraphLocation mPlannedParkingLocation;
    final GPSLocation mRoadEntryGeocode;
    final ArrayList<String> mScannableIds;
    final Long mServiceWindowEnd;
    final Long mServiceWindowStart;

    public RouteRequestPosition(GPSLocation gPSLocation, GPSLocation gPSLocation2, String str, String str2, Long l2, Long l3, ArrayList<String> arrayList, ECCompositeGraphLocation eCCompositeGraphLocation, RouteRequestPositionMetadata routeRequestPositionMetadata, boolean z2) {
        this.mLocation = gPSLocation;
        this.mRoadEntryGeocode = gPSLocation2;
        this.mAddressString = str;
        this.mAddressId = str2;
        this.mServiceWindowStart = l2;
        this.mServiceWindowEnd = l3;
        this.mScannableIds = arrayList;
        this.mPlannedParkingLocation = eCCompositeGraphLocation;
        this.mMetadata = routeRequestPositionMetadata;
        this.mIsEligiblePlannedParking = z2;
    }

    public boolean equals(Object obj) {
        GPSLocation gPSLocation;
        String str;
        String str2;
        Long l2;
        Long l3;
        ArrayList<String> arrayList;
        ECCompositeGraphLocation eCCompositeGraphLocation;
        RouteRequestPositionMetadata routeRequestPositionMetadata;
        if (!(obj instanceof RouteRequestPosition)) {
            return false;
        }
        RouteRequestPosition routeRequestPosition = (RouteRequestPosition) obj;
        return this.mLocation.equals(routeRequestPosition.mLocation) && (((gPSLocation = this.mRoadEntryGeocode) == null && routeRequestPosition.mRoadEntryGeocode == null) || (gPSLocation != null && gPSLocation.equals(routeRequestPosition.mRoadEntryGeocode))) && ((((str = this.mAddressString) == null && routeRequestPosition.mAddressString == null) || (str != null && str.equals(routeRequestPosition.mAddressString))) && ((((str2 = this.mAddressId) == null && routeRequestPosition.mAddressId == null) || (str2 != null && str2.equals(routeRequestPosition.mAddressId))) && ((((l2 = this.mServiceWindowStart) == null && routeRequestPosition.mServiceWindowStart == null) || (l2 != null && l2.equals(routeRequestPosition.mServiceWindowStart))) && ((((l3 = this.mServiceWindowEnd) == null && routeRequestPosition.mServiceWindowEnd == null) || (l3 != null && l3.equals(routeRequestPosition.mServiceWindowEnd))) && ((((arrayList = this.mScannableIds) == null && routeRequestPosition.mScannableIds == null) || (arrayList != null && arrayList.equals(routeRequestPosition.mScannableIds))) && ((((eCCompositeGraphLocation = this.mPlannedParkingLocation) == null && routeRequestPosition.mPlannedParkingLocation == null) || (eCCompositeGraphLocation != null && eCCompositeGraphLocation.equals(routeRequestPosition.mPlannedParkingLocation))) && ((((routeRequestPositionMetadata = this.mMetadata) == null && routeRequestPosition.mMetadata == null) || (routeRequestPositionMetadata != null && routeRequestPositionMetadata.equals(routeRequestPosition.mMetadata))) && this.mIsEligiblePlannedParking == routeRequestPosition.mIsEligiblePlannedParking)))))));
    }

    public String getAddressId() {
        return this.mAddressId;
    }

    public String getAddressString() {
        return this.mAddressString;
    }

    public boolean getIsEligiblePlannedParking() {
        return this.mIsEligiblePlannedParking;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public RouteRequestPositionMetadata getMetadata() {
        return this.mMetadata;
    }

    public ECCompositeGraphLocation getPlannedParkingLocation() {
        return this.mPlannedParkingLocation;
    }

    public GPSLocation getRoadEntryGeocode() {
        return this.mRoadEntryGeocode;
    }

    public ArrayList<String> getScannableIds() {
        return this.mScannableIds;
    }

    public Long getServiceWindowEnd() {
        return this.mServiceWindowEnd;
    }

    public Long getServiceWindowStart() {
        return this.mServiceWindowStart;
    }

    public int hashCode() {
        int iHashCode = (this.mLocation.hashCode() + ErrorCode.SYNC_EES) * 31;
        GPSLocation gPSLocation = this.mRoadEntryGeocode;
        int iHashCode2 = (iHashCode + (gPSLocation == null ? 0 : gPSLocation.hashCode())) * 31;
        String str = this.mAddressString;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mAddressId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.mServiceWindowStart;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.mServiceWindowEnd;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        ArrayList<String> arrayList = this.mScannableIds;
        int iHashCode7 = (iHashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ECCompositeGraphLocation eCCompositeGraphLocation = this.mPlannedParkingLocation;
        int iHashCode8 = (iHashCode7 + (eCCompositeGraphLocation == null ? 0 : eCCompositeGraphLocation.hashCode())) * 31;
        RouteRequestPositionMetadata routeRequestPositionMetadata = this.mMetadata;
        return ((iHashCode8 + (routeRequestPositionMetadata != null ? routeRequestPositionMetadata.hashCode() : 0)) * 31) + (this.mIsEligiblePlannedParking ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RouteRequestPosition{mLocation=");
        sb.append(this.mLocation);
        sb.append(",mRoadEntryGeocode=");
        sb.append(this.mRoadEntryGeocode);
        sb.append(",mAddressString=");
        sb.append(this.mAddressString);
        sb.append(",mAddressId=");
        sb.append(this.mAddressId);
        sb.append(",mServiceWindowStart=");
        sb.append(this.mServiceWindowStart);
        sb.append(",mServiceWindowEnd=");
        sb.append(this.mServiceWindowEnd);
        sb.append(",mScannableIds=");
        sb.append(this.mScannableIds);
        sb.append(",mPlannedParkingLocation=");
        sb.append(this.mPlannedParkingLocation);
        sb.append(",mMetadata=");
        sb.append(this.mMetadata);
        sb.append(",mIsEligiblePlannedParking=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mIsEligiblePlannedParking, VectorFormat.DEFAULT_SUFFIX);
    }
}
