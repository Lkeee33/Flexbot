package com.amazon.rabbit.speedtracker.gating;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitSpeedTrackerGate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/speedtracker/gating/RabbitSpeedTrackerGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "showDurationToast", "", "getShowDurationToast", "()Z", "isPrecisionTouchOn", "speedTrackerTelemetryClient", "Lcom/amazon/rabbit/speedtracker/gating/SpeedTrackerTelemetryClient;", "getSpeedTrackerTelemetryClient", "()Lcom/amazon/rabbit/speedtracker/gating/SpeedTrackerTelemetryClient;", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitSpeedTrackerGate {
    private final WeblabManager weblabManager;

    @Inject
    public RabbitSpeedTrackerGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public final boolean getShowDurationToast() {
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.RABBIT_SPEED_TRACKER;
        return weblabManager.isTreatment(weblab, "T2") || this.weblabManager.isTreatment(weblab, "T4");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final SpeedTrackerTelemetryClient getSpeedTrackerTelemetryClient() {
        String treatment = this.weblabManager.getTreatment(Weblab.RABBIT_BUGSNAG_SPEED_TRACKER);
        switch (treatment.hashCode()) {
            case 2653:
                if (treatment.equals("T1")) {
                    return SpeedTrackerTelemetryClient.BOTH;
                }
                break;
            case 2654:
                if (treatment.equals("T2")) {
                    return SpeedTrackerTelemetryClient.TELEMETRY;
                }
                break;
            case 2655:
                if (treatment.equals("T3")) {
                    return SpeedTrackerTelemetryClient.BOTH_TELEMETRY_REFINED;
                }
                break;
            case 2656:
                if (treatment.equals("T4")) {
                    return SpeedTrackerTelemetryClient.TELEMETRY_REFINED;
                }
                break;
        }
        return SpeedTrackerTelemetryClient.RAMP;
    }

    public final boolean isPrecisionTouchOn() {
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.RABBIT_SPEED_TRACKER;
        return weblabManager.isTreatment(weblab, "T3") || this.weblabManager.isTreatment(weblab, "T4");
    }
}
