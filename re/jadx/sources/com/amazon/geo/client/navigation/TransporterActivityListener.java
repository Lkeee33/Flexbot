package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class TransporterActivityListener {
    public abstract void parkingLocationWasAdjusted(ParkingLocation parkingLocation, ParkingLocation parkingLocation2);

    public abstract void parkingLocationWasCleared(TransporterActivitySource transporterActivitySource);

    public abstract void parkingLocationWasSet(ParkingLocation parkingLocation);

    public abstract void transporterActivityAdjusted(TransporterActivityState transporterActivityState, TransporterActivityState transporterActivityState2);

    public abstract void transporterActivityChanged(TransporterActivityState transporterActivityState, TransporterActivityState transporterActivityState2);
}
