package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PreviewRouteResult {
    final NavigationMetadata mNavigationMetadata;
    final ArrayList<OfflineRegionMatch> mOfflineMatches;
    final String mPreviewId;
    final RouteRequest mRequest;
    final ApiDataSource mSource;
    final NavTripResponse mTripResponse;

    public PreviewRouteResult(String str, ApiDataSource apiDataSource, NavTripResponse navTripResponse, NavigationMetadata navigationMetadata, RouteRequest routeRequest, ArrayList<OfflineRegionMatch> arrayList) {
        this.mPreviewId = str;
        this.mSource = apiDataSource;
        this.mTripResponse = navTripResponse;
        this.mNavigationMetadata = navigationMetadata;
        this.mRequest = routeRequest;
        this.mOfflineMatches = arrayList;
    }

    public NavigationMetadata getNavigationMetadata() {
        return this.mNavigationMetadata;
    }

    public ArrayList<OfflineRegionMatch> getOfflineMatches() {
        return this.mOfflineMatches;
    }

    public String getPreviewId() {
        return this.mPreviewId;
    }

    public RouteRequest getRequest() {
        return this.mRequest;
    }

    public ApiDataSource getSource() {
        return this.mSource;
    }

    public NavTripResponse getTripResponse() {
        return this.mTripResponse;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PreviewRouteResult{mPreviewId=");
        sb.append(this.mPreviewId);
        sb.append(",mSource=");
        sb.append(this.mSource);
        sb.append(",mTripResponse=");
        sb.append(this.mTripResponse);
        sb.append(",mNavigationMetadata=");
        sb.append(this.mNavigationMetadata);
        sb.append(",mRequest=");
        sb.append(this.mRequest);
        sb.append(",mOfflineMatches=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mOfflineMatches, VectorFormat.DEFAULT_SUFFIX);
    }
}
