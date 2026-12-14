package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RouteRequestPositionMetadata {
    final String mSubRouteId;

    public RouteRequestPositionMetadata(String str) {
        this.mSubRouteId = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof RouteRequestPositionMetadata) {
            return this.mSubRouteId.equals(((RouteRequestPositionMetadata) obj).mSubRouteId);
        }
        return false;
    }

    public String getSubRouteId() {
        return this.mSubRouteId;
    }

    public int hashCode() {
        return this.mSubRouteId.hashCode() + ErrorCode.SYNC_EES;
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("RouteRequestPositionMetadata{mSubRouteId="), this.mSubRouteId, VectorFormat.DEFAULT_SUFFIX);
    }
}
