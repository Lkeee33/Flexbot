package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GCSResultAddress {
    final GCSResultAddressAttributes mAttributes;
    final String mFullAddress;
    final GCSMatchCode mMatchCode;
    final String mPostalCode;

    public GCSResultAddress(String str, GCSResultAddressAttributes gCSResultAddressAttributes, GCSMatchCode gCSMatchCode, String str2) {
        this.mFullAddress = str;
        this.mAttributes = gCSResultAddressAttributes;
        this.mMatchCode = gCSMatchCode;
        this.mPostalCode = str2;
    }

    public GCSResultAddressAttributes getAttributes() {
        return this.mAttributes;
    }

    public String getFullAddress() {
        return this.mFullAddress;
    }

    public GCSMatchCode getMatchCode() {
        return this.mMatchCode;
    }

    public String getPostalCode() {
        return this.mPostalCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GCSResultAddress{mFullAddress=");
        sb.append(this.mFullAddress);
        sb.append(",mAttributes=");
        sb.append(this.mAttributes);
        sb.append(",mMatchCode=");
        sb.append(this.mMatchCode);
        sb.append(",mPostalCode=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mPostalCode, VectorFormat.DEFAULT_SUFFIX);
    }
}
