package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ParkingLocation {
    final GPSLocation mLocation;
    final ArrayList<GPSLocation> mLocationTrace;
    final ParkingProcessingMetrics mMetrics;
    final TransporterActivitySource mSource;
    final Date mTimestamp;
    final String mUuid;

    public ParkingLocation(Date date, GPSLocation gPSLocation, ArrayList<GPSLocation> arrayList, TransporterActivitySource transporterActivitySource, String str, ParkingProcessingMetrics parkingProcessingMetrics) {
        this.mTimestamp = date;
        this.mLocation = gPSLocation;
        this.mLocationTrace = arrayList;
        this.mSource = transporterActivitySource;
        this.mUuid = str;
        this.mMetrics = parkingProcessingMetrics;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public ArrayList<GPSLocation> getLocationTrace() {
        return this.mLocationTrace;
    }

    public ParkingProcessingMetrics getMetrics() {
        return this.mMetrics;
    }

    public TransporterActivitySource getSource() {
        return this.mSource;
    }

    public Date getTimestamp() {
        return this.mTimestamp;
    }

    public String getUuid() {
        return this.mUuid;
    }

    public String toString() {
        return "ParkingLocation{mTimestamp=" + this.mTimestamp + ",mLocation=" + this.mLocation + ",mLocationTrace=" + this.mLocationTrace + ",mSource=" + this.mSource + ",mUuid=" + this.mUuid + ",mMetrics=" + this.mMetrics + VectorFormat.DEFAULT_SUFFIX;
    }
}
