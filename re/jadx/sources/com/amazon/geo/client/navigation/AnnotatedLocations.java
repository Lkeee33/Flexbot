package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class AnnotatedLocations {
    final ArrayList<GPSLocation> mLocations;
    final TransporterActivityRange mRange;

    public AnnotatedLocations(TransporterActivityRange transporterActivityRange, ArrayList<GPSLocation> arrayList) {
        this.mRange = transporterActivityRange;
        this.mLocations = arrayList;
    }

    public ArrayList<GPSLocation> getLocations() {
        return this.mLocations;
    }

    public TransporterActivityRange getRange() {
        return this.mRange;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AnnotatedLocations{mRange=");
        sb.append(this.mRange);
        sb.append(",mLocations=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mLocations, VectorFormat.DEFAULT_SUFFIX);
    }
}
