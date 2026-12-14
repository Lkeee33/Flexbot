package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GCSResultAddressAttributes {
    final String mHouseNumber;
    final String mStreet;

    public GCSResultAddressAttributes(String str, String str2) {
        this.mHouseNumber = str;
        this.mStreet = str2;
    }

    public String getHouseNumber() {
        return this.mHouseNumber;
    }

    public String getStreet() {
        return this.mStreet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GCSResultAddressAttributes{mHouseNumber=");
        sb.append(this.mHouseNumber);
        sb.append(",mStreet=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mStreet, VectorFormat.DEFAULT_SUFFIX);
    }
}
