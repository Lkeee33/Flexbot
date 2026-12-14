package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class StopLocation {
    private final StopAddress address;
    private final String addressId;
    private final List<Geocode> geocodes;

    public StopLocation(String str, StopAddress stopAddress) {
        this(str, stopAddress, (List<Geocode>) Collections.EMPTY_LIST);
    }

    public StopLocation(String str, StopAddress stopAddress, Geocode geocode) {
        this.addressId = str;
        this.address = stopAddress;
        this.geocodes = geocode != null ? Collections.singletonList(geocode) : Collections.EMPTY_LIST;
    }

    public StopLocation(String str, StopAddress stopAddress, List<Geocode> list) {
        this.addressId = str;
        this.address = stopAddress;
        this.geocodes = list == null ? Collections.EMPTY_LIST : list;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof StopLocation;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StopLocation)) {
            return false;
        }
        StopLocation stopLocation = (StopLocation) obj;
        if (!stopLocation.canEqual(this)) {
            return false;
        }
        String addressId = getAddressId();
        String addressId2 = stopLocation.getAddressId();
        if (addressId != null ? !addressId.equals(addressId2) : addressId2 != null) {
            return false;
        }
        StopAddress address = getAddress();
        StopAddress address2 = stopLocation.getAddress();
        if (address != null ? !address.equals(address2) : address2 != null) {
            return false;
        }
        List<Geocode> geocodes = getGeocodes();
        List<Geocode> geocodes2 = stopLocation.getGeocodes();
        return geocodes != null ? geocodes.equals(geocodes2) : geocodes2 == null;
    }

    public StopAddress getAddress() {
        return this.address;
    }

    public String getAddressId() {
        return this.addressId;
    }

    public Geocode getGeocode() {
        if (this.geocodes.size() > 0) {
            return this.geocodes.get(0);
        }
        return null;
    }

    public List<Geocode> getGeocodes() {
        return this.geocodes;
    }

    public int hashCode() {
        String addressId = getAddressId();
        int iHashCode = addressId == null ? 0 : addressId.hashCode();
        StopAddress address = getAddress();
        int i2 = (iHashCode + 59) * 59;
        int iHashCode2 = address == null ? 0 : address.hashCode();
        List<Geocode> geocodes = getGeocodes();
        return ((i2 + iHashCode2) * 59) + (geocodes != null ? geocodes.hashCode() : 0);
    }

    public String toString() {
        return "StopLocation(addressId=" + getAddressId() + ", address=" + getAddress() + ", geocodes=" + getGeocodes() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
