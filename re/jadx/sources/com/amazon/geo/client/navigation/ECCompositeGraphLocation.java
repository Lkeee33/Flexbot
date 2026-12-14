package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECCompositeGraphLocation {
    final ArrayList<ECGraphLocation> mGraphLocations;
    final Coordinate mReferenceLocation;

    public ECCompositeGraphLocation(Coordinate coordinate, ArrayList<ECGraphLocation> arrayList) {
        this.mReferenceLocation = coordinate;
        this.mGraphLocations = arrayList;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ECCompositeGraphLocation)) {
            return false;
        }
        ECCompositeGraphLocation eCCompositeGraphLocation = (ECCompositeGraphLocation) obj;
        return this.mReferenceLocation.equals(eCCompositeGraphLocation.mReferenceLocation) && this.mGraphLocations.equals(eCCompositeGraphLocation.mGraphLocations);
    }

    public ArrayList<ECGraphLocation> getGraphLocations() {
        return this.mGraphLocations;
    }

    public Coordinate getReferenceLocation() {
        return this.mReferenceLocation;
    }

    public int hashCode() {
        return this.mGraphLocations.hashCode() + ((this.mReferenceLocation.hashCode() + ErrorCode.SYNC_EES) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ECCompositeGraphLocation{mReferenceLocation=");
        sb.append(this.mReferenceLocation);
        sb.append(",mGraphLocations=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mGraphLocations, VectorFormat.DEFAULT_SUFFIX);
    }
}
