package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ManeuverUpdate {
    final Maneuver mManeuver;
    final ArrayList<Maneuver> mRemainingManeuvers;

    public ManeuverUpdate(Maneuver maneuver, ArrayList<Maneuver> arrayList) {
        this.mManeuver = maneuver;
        this.mRemainingManeuvers = arrayList;
    }

    public Maneuver getManeuver() {
        return this.mManeuver;
    }

    public ArrayList<Maneuver> getRemainingManeuvers() {
        return this.mRemainingManeuvers;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ManeuverUpdate{mManeuver=");
        sb.append(this.mManeuver);
        sb.append(",mRemainingManeuvers=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mRemainingManeuvers, VectorFormat.DEFAULT_SUFFIX);
    }
}
