package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LaneDetails {
    final LaneManeuverType mGuidance;
    final int mIndex;
    final ArrayList<LaneManeuverType> mPossible;

    public LaneDetails(LaneManeuverType laneManeuverType, int i2, ArrayList<LaneManeuverType> arrayList) {
        this.mGuidance = laneManeuverType;
        this.mIndex = i2;
        this.mPossible = arrayList;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LaneDetails)) {
            return false;
        }
        LaneDetails laneDetails = (LaneDetails) obj;
        LaneManeuverType laneManeuverType = this.mGuidance;
        return ((laneManeuverType == null && laneDetails.mGuidance == null) || (laneManeuverType != null && laneManeuverType.equals(laneDetails.mGuidance))) && this.mIndex == laneDetails.mIndex && this.mPossible.equals(laneDetails.mPossible);
    }

    public LaneManeuverType getGuidance() {
        return this.mGuidance;
    }

    public int getIndex() {
        return this.mIndex;
    }

    public ArrayList<LaneManeuverType> getPossible() {
        return this.mPossible;
    }

    public int hashCode() {
        LaneManeuverType laneManeuverType = this.mGuidance;
        return this.mPossible.hashCode() + ((((ErrorCode.SYNC_EES + (laneManeuverType == null ? 0 : laneManeuverType.hashCode())) * 31) + this.mIndex) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LaneDetails{mGuidance=");
        sb.append(this.mGuidance);
        sb.append(",mIndex=");
        sb.append(this.mIndex);
        sb.append(",mPossible=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mPossible, VectorFormat.DEFAULT_SUFFIX);
    }
}
