package com.amazon.driversafety.rabbit.enforcement.telemetryalert;

import com.amazon.driversafety.telematics.event.EventContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: TelemetryAlertManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/telemetryalert/TelemetryAlertManager;", "", "recordAlert", "", "eventContext", "Lcom/amazon/driversafety/telematics/event/EventContext;", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TelemetryAlertManager {
    void recordAlert(EventContext eventContext);
}
