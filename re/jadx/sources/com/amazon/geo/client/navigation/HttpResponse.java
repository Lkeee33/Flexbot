package com.amazon.geo.client.navigation;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.HashMap;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class HttpResponse {
    final String mData;
    final boolean mError;
    final HashMap<String, String> mHeaders;
    final short mHttpCode;

    public HttpResponse(boolean z2, HashMap<String, String> map, String str, short s2) {
        this.mError = z2;
        this.mHeaders = map;
        this.mData = str;
        this.mHttpCode = s2;
    }

    public String getData() {
        return this.mData;
    }

    public boolean getError() {
        return this.mError;
    }

    public HashMap<String, String> getHeaders() {
        return this.mHeaders;
    }

    public short getHttpCode() {
        return this.mHttpCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HttpResponse{mError=");
        sb.append(this.mError);
        sb.append(",mHeaders=");
        sb.append(this.mHeaders);
        sb.append(",mData=");
        sb.append(this.mData);
        sb.append(",mHttpCode=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.mHttpCode, sb);
    }
}
