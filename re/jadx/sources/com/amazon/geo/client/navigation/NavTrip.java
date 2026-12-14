package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NavTrip {
    final ArrayList<Route> mLegs;
    final NavTripContext mTripContext;
    final String mTripId;

    public NavTrip(String str, NavTripContext navTripContext, ArrayList<Route> arrayList) {
        this.mTripId = str;
        this.mTripContext = navTripContext;
        this.mLegs = arrayList;
    }

    public ArrayList<Route> getLegs() {
        return this.mLegs;
    }

    public NavTripContext getTripContext() {
        return this.mTripContext;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavTrip{mTripId=");
        sb.append(this.mTripId);
        sb.append(",mTripContext=");
        sb.append(this.mTripContext);
        sb.append(",mLegs=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mLegs, VectorFormat.DEFAULT_SUFFIX);
    }
}
