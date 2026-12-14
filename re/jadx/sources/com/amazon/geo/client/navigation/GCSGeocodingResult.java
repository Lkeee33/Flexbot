package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GCSGeocodingResult {
    final GCSResultAddress mAddress;
    final ArrayList<GCSResultGeocode> mGeocodes;

    public GCSGeocodingResult(GCSResultAddress gCSResultAddress, ArrayList<GCSResultGeocode> arrayList) {
        this.mAddress = gCSResultAddress;
        this.mGeocodes = arrayList;
    }

    public GCSResultAddress getAddress() {
        return this.mAddress;
    }

    public ArrayList<GCSResultGeocode> getGeocodes() {
        return this.mGeocodes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GCSGeocodingResult{mAddress=");
        sb.append(this.mAddress);
        sb.append(",mGeocodes=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mGeocodes, VectorFormat.DEFAULT_SUFFIX);
    }
}
