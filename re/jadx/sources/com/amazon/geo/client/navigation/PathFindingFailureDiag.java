package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PathFindingFailureDiag {
    final PathFindingFailureDiagCoraltype mCoralType;
    final NetworkLocation mEnd;
    final int mErrorCode;
    final ErrorLevel mLevel;
    final String mMessage;
    final NetworkLocation mStart;
    final PathFindingFailureDiagType mType;

    public PathFindingFailureDiag(NetworkLocation networkLocation, NetworkLocation networkLocation2, int i2, PathFindingFailureDiagType pathFindingFailureDiagType, PathFindingFailureDiagCoraltype pathFindingFailureDiagCoraltype, ErrorLevel errorLevel, String str) {
        this.mEnd = networkLocation;
        this.mStart = networkLocation2;
        this.mErrorCode = i2;
        this.mType = pathFindingFailureDiagType;
        this.mCoralType = pathFindingFailureDiagCoraltype;
        this.mLevel = errorLevel;
        this.mMessage = str;
    }

    public PathFindingFailureDiagCoraltype getCoralType() {
        return this.mCoralType;
    }

    public NetworkLocation getEnd() {
        return this.mEnd;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public ErrorLevel getLevel() {
        return this.mLevel;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public NetworkLocation getStart() {
        return this.mStart;
    }

    public PathFindingFailureDiagType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PathFindingFailureDiag{mEnd=");
        sb.append(this.mEnd);
        sb.append(",mStart=");
        sb.append(this.mStart);
        sb.append(",mErrorCode=");
        sb.append(this.mErrorCode);
        sb.append(",mType=");
        sb.append(this.mType);
        sb.append(",mCoralType=");
        sb.append(this.mCoralType);
        sb.append(",mLevel=");
        sb.append(this.mLevel);
        sb.append(",mMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mMessage, VectorFormat.DEFAULT_SUFFIX);
    }
}
