package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GCSQueryAddress {
    final String mAddressId;
    final String mCity;
    final String mDistrict;
    final String mLine1;
    final String mLine2;
    final String mLine3;
    final String mPostalCode;
    final String mState;

    public GCSQueryAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.mAddressId = str;
        this.mState = str2;
        this.mCity = str3;
        this.mDistrict = str4;
        this.mLine1 = str5;
        this.mLine2 = str6;
        this.mLine3 = str7;
        this.mPostalCode = str8;
    }

    public String getAddressId() {
        return this.mAddressId;
    }

    public String getCity() {
        return this.mCity;
    }

    public String getDistrict() {
        return this.mDistrict;
    }

    public String getLine1() {
        return this.mLine1;
    }

    public String getLine2() {
        return this.mLine2;
    }

    public String getLine3() {
        return this.mLine3;
    }

    public String getPostalCode() {
        return this.mPostalCode;
    }

    public String getState() {
        return this.mState;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GCSQueryAddress{mAddressId=");
        sb.append(this.mAddressId);
        sb.append(",mState=");
        sb.append(this.mState);
        sb.append(",mCity=");
        sb.append(this.mCity);
        sb.append(",mDistrict=");
        sb.append(this.mDistrict);
        sb.append(",mLine1=");
        sb.append(this.mLine1);
        sb.append(",mLine2=");
        sb.append(this.mLine2);
        sb.append(",mLine3=");
        sb.append(this.mLine3);
        sb.append(",mPostalCode=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mPostalCode, VectorFormat.DEFAULT_SUFFIX);
    }
}
