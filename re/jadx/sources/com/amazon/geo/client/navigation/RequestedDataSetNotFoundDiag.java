package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RequestedDataSetNotFoundDiag {
    final RequestedDataSetNotFoundDiagCoraltype mCoralType;
    final String mDataSetIdRequested;
    final ErrorLevel mLevel;
    final String mMessage;
    final RequestedDataSetNotFoundDiagType mType;

    public RequestedDataSetNotFoundDiag(String str, RequestedDataSetNotFoundDiagType requestedDataSetNotFoundDiagType, RequestedDataSetNotFoundDiagCoraltype requestedDataSetNotFoundDiagCoraltype, ErrorLevel errorLevel, String str2) {
        this.mDataSetIdRequested = str;
        this.mType = requestedDataSetNotFoundDiagType;
        this.mCoralType = requestedDataSetNotFoundDiagCoraltype;
        this.mLevel = errorLevel;
        this.mMessage = str2;
    }

    public RequestedDataSetNotFoundDiagCoraltype getCoralType() {
        return this.mCoralType;
    }

    public String getDataSetIdRequested() {
        return this.mDataSetIdRequested;
    }

    public ErrorLevel getLevel() {
        return this.mLevel;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public RequestedDataSetNotFoundDiagType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RequestedDataSetNotFoundDiag{mDataSetIdRequested=");
        sb.append(this.mDataSetIdRequested);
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
