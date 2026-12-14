package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NavTripResponse {
    final NavTrip mCurrentTrip;
    final ArrayList<NavTrip> mTrips;

    public NavTripResponse(NavTrip navTrip, ArrayList<NavTrip> arrayList) {
        this.mCurrentTrip = navTrip;
        this.mTrips = arrayList;
    }

    public NavTrip getCurrentTrip() {
        return this.mCurrentTrip;
    }

    public ArrayList<NavTrip> getTrips() {
        return this.mTrips;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavTripResponse{mCurrentTrip=");
        sb.append(this.mCurrentTrip);
        sb.append(",mTrips=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mTrips, VectorFormat.DEFAULT_SUFFIX);
    }
}
