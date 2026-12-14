package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GeocodingResult {
    final ResultAddress mAddress;
    final ArrayList<ResultGeocode> mGeocodes;

    public GeocodingResult(ResultAddress resultAddress, ArrayList<ResultGeocode> arrayList) {
        this.mAddress = resultAddress;
        this.mGeocodes = arrayList;
    }

    public ResultAddress getAddress() {
        return this.mAddress;
    }

    public ArrayList<ResultGeocode> getGeocodes() {
        return this.mGeocodes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GeocodingResult{mAddress=");
        sb.append(this.mAddress);
        sb.append(",mGeocodes=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mGeocodes, VectorFormat.DEFAULT_SUFFIX);
    }
}
