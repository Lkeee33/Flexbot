package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NavStreetNames {
    final int mFirstPointIndex;
    final ArrayList<String> mNames;
    final String mRoadClass;
    final ArrayList<String> mRoutes;

    public NavStreetNames(int i2, ArrayList<String> arrayList, String str, ArrayList<String> arrayList2) {
        this.mFirstPointIndex = i2;
        this.mNames = arrayList;
        this.mRoadClass = str;
        this.mRoutes = arrayList2;
    }

    public int getFirstPointIndex() {
        return this.mFirstPointIndex;
    }

    public ArrayList<String> getNames() {
        return this.mNames;
    }

    public String getRoadClass() {
        return this.mRoadClass;
    }

    public ArrayList<String> getRoutes() {
        return this.mRoutes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavStreetNames{mFirstPointIndex=");
        sb.append(this.mFirstPointIndex);
        sb.append(",mNames=");
        sb.append(this.mNames);
        sb.append(",mRoadClass=");
        sb.append(this.mRoadClass);
        sb.append(",mRoutes=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mRoutes, VectorFormat.DEFAULT_SUFFIX);
    }
}
