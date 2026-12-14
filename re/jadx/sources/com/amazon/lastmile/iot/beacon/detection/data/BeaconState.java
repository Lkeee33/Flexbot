package com.amazon.lastmile.iot.beacon.detection.data;

import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;

/* JADX INFO: loaded from: classes25.dex */
public enum BeaconState {
    IDLE("-"),
    IN(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE),
    OUT_BOUNDARY("NEAR"),
    OUT("FAR");

    private String name;

    BeaconState(String str) {
        this.name = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
