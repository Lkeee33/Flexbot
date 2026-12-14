package com.amazon.geo.client.navigation;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GetGeocodeRequest {
    final QueryAddress mAddress;
    final String mCountry;
    final String mLanguage;
    final Integer mMaxResults;

    public GetGeocodeRequest(String str, String str2, QueryAddress queryAddress, Integer num) {
        this.mCountry = str;
        this.mLanguage = str2;
        this.mAddress = queryAddress;
        this.mMaxResults = num;
    }

    public QueryAddress getAddress() {
        return this.mAddress;
    }

    public String getCountry() {
        return this.mCountry;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public Integer getMaxResults() {
        return this.mMaxResults;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetGeocodeRequest{mCountry=");
        sb.append(this.mCountry);
        sb.append(",mLanguage=");
        sb.append(this.mLanguage);
        sb.append(",mAddress=");
        sb.append(this.mAddress);
        sb.append(",mMaxResults=");
        return Transition$$ExternalSyntheticLambda2.m(sb, this.mMaxResults, VectorFormat.DEFAULT_SUFFIX);
    }
}
