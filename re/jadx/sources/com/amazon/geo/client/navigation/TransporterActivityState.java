package com.amazon.geo.client.navigation;

import com.amazon.rabbit.android.error.ErrorCode;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TransporterActivityState {
    final TransporterActivity mActivity;
    final GPSLocation mLocation;
    final TransporterActivitySource mSource;
    final Date mTimestamp;

    public TransporterActivityState(TransporterActivity transporterActivity, TransporterActivitySource transporterActivitySource, Date date, GPSLocation gPSLocation) {
        this.mActivity = transporterActivity;
        this.mSource = transporterActivitySource;
        this.mTimestamp = date;
        this.mLocation = gPSLocation;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransporterActivityState)) {
            return false;
        }
        TransporterActivityState transporterActivityState = (TransporterActivityState) obj;
        if (this.mActivity == transporterActivityState.mActivity && this.mSource == transporterActivityState.mSource && this.mTimestamp.equals(transporterActivityState.mTimestamp)) {
            GPSLocation gPSLocation = this.mLocation;
            if (gPSLocation == null && transporterActivityState.mLocation == null) {
                return true;
            }
            if (gPSLocation != null && gPSLocation.equals(transporterActivityState.mLocation)) {
                return true;
            }
        }
        return false;
    }

    public TransporterActivity getActivity() {
        return this.mActivity;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public TransporterActivitySource getSource() {
        return this.mSource;
    }

    public Date getTimestamp() {
        return this.mTimestamp;
    }

    public int hashCode() {
        int iHashCode = (this.mTimestamp.hashCode() + ((this.mSource.hashCode() + ((this.mActivity.hashCode() + ErrorCode.SYNC_EES) * 31)) * 31)) * 31;
        GPSLocation gPSLocation = this.mLocation;
        return iHashCode + (gPSLocation == null ? 0 : gPSLocation.hashCode());
    }

    public String toString() {
        return "TransporterActivityState{mActivity=" + this.mActivity + ",mSource=" + this.mSource + ",mTimestamp=" + this.mTimestamp + ",mLocation=" + this.mLocation + VectorFormat.DEFAULT_SUFFIX;
    }
}
