package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LaneGuidanceUpdate {
    final ArrayList<LaneDetails> mLanes;

    public LaneGuidanceUpdate(ArrayList<LaneDetails> arrayList) {
        this.mLanes = arrayList;
    }

    public ArrayList<LaneDetails> getLanes() {
        return this.mLanes;
    }

    public String toString() {
        return SavedStateReader$$ExternalSyntheticOutline0.m(new StringBuilder("LaneGuidanceUpdate{mLanes="), this.mLanes, VectorFormat.DEFAULT_SUFFIX);
    }
}
