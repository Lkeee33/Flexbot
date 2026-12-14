package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LaneInfo {
    final TransitionManeuverType mGuidance;
    final Integer mIndex;
    final ArrayList<TransitionManeuverType> mPossible;

    public LaneInfo(TransitionManeuverType transitionManeuverType, Integer num, ArrayList<TransitionManeuverType> arrayList) {
        this.mGuidance = transitionManeuverType;
        this.mIndex = num;
        this.mPossible = arrayList;
    }

    public TransitionManeuverType getGuidance() {
        return this.mGuidance;
    }

    public Integer getIndex() {
        return this.mIndex;
    }

    public ArrayList<TransitionManeuverType> getPossible() {
        return this.mPossible;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LaneInfo{mGuidance=");
        sb.append(this.mGuidance);
        sb.append(",mIndex=");
        sb.append(this.mIndex);
        sb.append(",mPossible=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mPossible, VectorFormat.DEFAULT_SUFFIX);
    }
}
