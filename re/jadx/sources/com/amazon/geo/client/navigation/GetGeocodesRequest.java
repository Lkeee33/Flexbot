package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GetGeocodesRequest {
    final String mCountry;
    final String mLanguage;

    public GetGeocodesRequest(String str, String str2) {
        this.mCountry = str;
        this.mLanguage = str2;
    }

    public String getCountry() {
        return this.mCountry;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetGeocodesRequest{mCountry=");
        sb.append(this.mCountry);
        sb.append(",mLanguage=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mLanguage, VectorFormat.DEFAULT_SUFFIX);
    }
}
