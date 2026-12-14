package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Trip {
    final ArrayList<Route> mAllRoutes;
    final Route mCurrentRoute;
    final ArrayList<Route> mMultiStopRoutes;

    public Trip(Route route, ArrayList<Route> arrayList, ArrayList<Route> arrayList2) {
        this.mCurrentRoute = route;
        this.mAllRoutes = arrayList;
        this.mMultiStopRoutes = arrayList2;
    }

    public ArrayList<Route> getAllRoutes() {
        return this.mAllRoutes;
    }

    public Route getCurrentRoute() {
        return this.mCurrentRoute;
    }

    public ArrayList<Route> getMultiStopRoutes() {
        return this.mMultiStopRoutes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Trip{mCurrentRoute=");
        sb.append(this.mCurrentRoute);
        sb.append(",mAllRoutes=");
        sb.append(this.mAllRoutes);
        sb.append(",mMultiStopRoutes=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mMultiStopRoutes, VectorFormat.DEFAULT_SUFFIX);
    }
}
