package com.amazon.driversafety.rabbit.enforcement.telemetryalert;

import com.amazon.driversafety.telematics.event.EventContext;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultTelemetryAlertManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/telemetryalert/DefaultTelemetryAlertManager;", "Lcom/amazon/driversafety/rabbit/enforcement/telemetryalert/TelemetryAlertManager;", "<init>", "()V", "recordAlert", "", "eventContext", "Lcom/amazon/driversafety/telematics/event/EventContext;", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultTelemetryAlertManager implements TelemetryAlertManager {
    @Override // com.amazon.driversafety.rabbit.enforcement.telemetryalert.TelemetryAlertManager
    public void recordAlert(EventContext eventContext) {
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Objects.toString(eventContext);
    }
}
