package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GuidanceTrip {
    final ArrayList<String> mLegs;
    final TripContext mTripContext;
    final String mTripId;

    public GuidanceTrip(String str, TripContext tripContext, ArrayList<String> arrayList) {
        this.mTripId = str;
        this.mTripContext = tripContext;
        this.mLegs = arrayList;
    }

    public ArrayList<String> getLegs() {
        return this.mLegs;
    }

    public TripContext getTripContext() {
        return this.mTripContext;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GuidanceTrip{mTripId=");
        sb.append(this.mTripId);
        sb.append(",mTripContext=");
        sb.append(this.mTripContext);
        sb.append(",mLegs=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mLegs, VectorFormat.DEFAULT_SUFFIX);
    }
}
