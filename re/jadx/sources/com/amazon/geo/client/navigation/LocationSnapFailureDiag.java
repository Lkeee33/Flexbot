package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LocationSnapFailureDiag {
    final LocationSnapFailureDiagCoraltype mCoralType;
    final ErrorLevel mLevel;
    final LocationChildren mLocation;
    final String mMessage;
    final LocationSnapFailureDiagSnaplocation mSnapLocation;
    final LocationSnapFailureDiagType mType;

    public LocationSnapFailureDiag(LocationChildren locationChildren, LocationSnapFailureDiagType locationSnapFailureDiagType, LocationSnapFailureDiagCoraltype locationSnapFailureDiagCoraltype, LocationSnapFailureDiagSnaplocation locationSnapFailureDiagSnaplocation, ErrorLevel errorLevel, String str) {
        this.mLocation = locationChildren;
        this.mType = locationSnapFailureDiagType;
        this.mCoralType = locationSnapFailureDiagCoraltype;
        this.mSnapLocation = locationSnapFailureDiagSnaplocation;
        this.mLevel = errorLevel;
        this.mMessage = str;
    }

    public LocationSnapFailureDiagCoraltype getCoralType() {
        return this.mCoralType;
    }

    public ErrorLevel getLevel() {
        return this.mLevel;
    }

    public LocationChildren getLocation() {
        return this.mLocation;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public LocationSnapFailureDiagSnaplocation getSnapLocation() {
        return this.mSnapLocation;
    }

    public LocationSnapFailureDiagType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LocationSnapFailureDiag{mLocation=");
        sb.append(this.mLocation);
        sb.append(",mType=");
        sb.append(this.mType);
        sb.append(",mCoralType=");
        sb.append(this.mCoralType);
        sb.append(",mSnapLocation=");
        sb.append(this.mSnapLocation);
        sb.append(",mLevel=");
        sb.append(this.mLevel);
        sb.append(",mMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mMessage, VectorFormat.DEFAULT_SUFFIX);
    }
}
