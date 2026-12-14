package com.amazon.lastmile.iot.beacon.detection.data;

/* JADX INFO: loaded from: classes25.dex */
public class BeaconEventData extends BeaconData {
    private BeaconEventType mEvent;

    public BeaconEventData() {
    }

    public BeaconEventData(long j2, BeaconEventType beaconEventType) {
        super(j2);
        this.mEvent = beaconEventType;
    }

    public BeaconEventType getEvent() {
        return this.mEvent;
    }

    public void setEvent(BeaconEventType beaconEventType) {
        this.mEvent = beaconEventType;
    }
}
