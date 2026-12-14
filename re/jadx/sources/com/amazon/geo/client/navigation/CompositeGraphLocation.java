package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class CompositeGraphLocation {
    final ArrayList<GraphLocation> mGraphLocations;
    final ArrayList<Double> mReferenceLocation;

    public CompositeGraphLocation(ArrayList<Double> arrayList, ArrayList<GraphLocation> arrayList2) {
        this.mReferenceLocation = arrayList;
        this.mGraphLocations = arrayList2;
    }

    public ArrayList<GraphLocation> getGraphLocations() {
        return this.mGraphLocations;
    }

    public ArrayList<Double> getReferenceLocation() {
        return this.mReferenceLocation;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CompositeGraphLocation{mReferenceLocation=");
        sb.append(this.mReferenceLocation);
        sb.append(",mGraphLocations=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mGraphLocations, VectorFormat.DEFAULT_SUFFIX);
    }
}
