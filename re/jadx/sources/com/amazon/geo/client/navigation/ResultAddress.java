package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ResultAddress {
    final Attributes mAttributes;
    final String mFullAddress;
    final MatchCode mMatchCode;
    final String mPostalCode;

    public ResultAddress(String str, Attributes attributes, MatchCode matchCode, String str2) {
        this.mFullAddress = str;
        this.mAttributes = attributes;
        this.mMatchCode = matchCode;
        this.mPostalCode = str2;
    }

    public Attributes getAttributes() {
        return this.mAttributes;
    }

    public String getFullAddress() {
        return this.mFullAddress;
    }

    public MatchCode getMatchCode() {
        return this.mMatchCode;
    }

    public String getPostalCode() {
        return this.mPostalCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ResultAddress{mFullAddress=");
        sb.append(this.mFullAddress);
        sb.append(",mAttributes=");
        sb.append(this.mAttributes);
        sb.append(",mMatchCode=");
        sb.append(this.mMatchCode);
        sb.append(",mPostalCode=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mPostalCode, VectorFormat.DEFAULT_SUFFIX);
    }
}
