package com.amazon.driversafety.telematics.event;

import kotlin.Metadata;

/* JADX INFO: compiled from: EventWatcher.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/telematics/event/EventWatcher;", "", "receiveEvents", "", "events", "", "Lcom/amazon/driversafety/telematics/event/EventContext;", "([Lcom/amazon/driversafety/telematics/event/EventContext;)V", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EventWatcher {
    void receiveEvents(EventContext[] events);
}
