package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class SequenceStopActivity extends SequenceActivity {
    private final StopWindow actionWindow;
    private final boolean allowAdditionalPackagePickup;
    private final String beaconConfig;
    private final StopLocation location;
    private final String routeId;

    public SequenceStopActivity(String str, String str2, Long l2, List<SequenceOperation> list, StopLocation stopLocation, StopWindow stopWindow, String str3, boolean z2, String str4) {
        super(str, str2, l2, list);
        this.location = stopLocation;
        this.actionWindow = stopWindow;
        this.beaconConfig = str3;
        this.allowAdditionalPackagePickup = z2;
        this.routeId = str4;
    }

    public StopWindow getActionWindow() {
        return this.actionWindow;
    }

    public String getBeaconConfig() {
        return this.beaconConfig;
    }

    public StopLocation getLocation() {
        return this.location;
    }

    public String getRouteId() {
        return this.routeId;
    }

    public boolean isAllowAdditionalPackagePickup() {
        return this.allowAdditionalPackagePickup;
    }

    @Override // com.amazon.transportstops.model.SequenceActivity
    public String toString() {
        return "SequenceStopActivity(super=" + super.toString() + ", location=" + getLocation() + ", actionWindow=" + getActionWindow() + ", beaconConfig=" + getBeaconConfig() + ", allowAdditionalPackagePickup=" + isAllowAdditionalPackagePickup() + ", routeId=" + getRouteId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
