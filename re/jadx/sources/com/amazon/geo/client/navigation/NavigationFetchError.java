package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NavigationFetchError {
    final int mErrorCode;
    final String mMessage;
    final ArrayList<OfflineRegionMatch> mOfflineMatches;
    final RouteRequest mRequest;
    final int mSecondaryErrorCode;
    final ApiDataSource mSource;

    public NavigationFetchError(ApiDataSource apiDataSource, RouteRequest routeRequest, ArrayList<OfflineRegionMatch> arrayList, int i2, int i3, String str) {
        this.mSource = apiDataSource;
        this.mRequest = routeRequest;
        this.mOfflineMatches = arrayList;
        this.mErrorCode = i2;
        this.mSecondaryErrorCode = i3;
        this.mMessage = str;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public ArrayList<OfflineRegionMatch> getOfflineMatches() {
        return this.mOfflineMatches;
    }

    public RouteRequest getRequest() {
        return this.mRequest;
    }

    public int getSecondaryErrorCode() {
        return this.mSecondaryErrorCode;
    }

    public ApiDataSource getSource() {
        return this.mSource;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavigationFetchError{mSource=");
        sb.append(this.mSource);
        sb.append(",mRequest=");
        sb.append(this.mRequest);
        sb.append(",mOfflineMatches=");
        sb.append(this.mOfflineMatches);
        sb.append(",mErrorCode=");
        sb.append(this.mErrorCode);
        sb.append(",mSecondaryErrorCode=");
        sb.append(this.mSecondaryErrorCode);
        sb.append(",mMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mMessage, VectorFormat.DEFAULT_SUFFIX);
    }
}
