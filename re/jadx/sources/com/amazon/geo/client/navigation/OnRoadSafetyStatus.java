package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class OnRoadSafetyStatus {
    final GPSLocation mLocation;
    final ArrayList<Action> mPointActions;
    final ArrayList<ECSafetyCue> mSafetyCues;
    final ECRoadNetworkLocation mSnappedLocation;
    final Date mTimestamp;

    public OnRoadSafetyStatus(Date date, GPSLocation gPSLocation, ECRoadNetworkLocation eCRoadNetworkLocation, ArrayList<Action> arrayList, ArrayList<ECSafetyCue> arrayList2) {
        this.mTimestamp = date;
        this.mLocation = gPSLocation;
        this.mSnappedLocation = eCRoadNetworkLocation;
        this.mPointActions = arrayList;
        this.mSafetyCues = arrayList2;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public ArrayList<Action> getPointActions() {
        return this.mPointActions;
    }

    public ArrayList<ECSafetyCue> getSafetyCues() {
        return this.mSafetyCues;
    }

    public ECRoadNetworkLocation getSnappedLocation() {
        return this.mSnappedLocation;
    }

    public Date getTimestamp() {
        return this.mTimestamp;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OnRoadSafetyStatus{mTimestamp=");
        sb.append(this.mTimestamp);
        sb.append(",mLocation=");
        sb.append(this.mLocation);
        sb.append(",mSnappedLocation=");
        sb.append(this.mSnappedLocation);
        sb.append(",mPointActions=");
        sb.append(this.mPointActions);
        sb.append(",mSafetyCues=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mSafetyCues, VectorFormat.DEFAULT_SUFFIX);
    }
}
