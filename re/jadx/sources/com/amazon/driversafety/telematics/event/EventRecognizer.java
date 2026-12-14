package com.amazon.driversafety.telematics.event;

import com.amazon.driversafety.telematics.Acceleration;
import com.amazon.driversafety.telematics.positioning.Position;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventRecognizer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/telematics/event/EventRecognizer;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/driversafety/telematics/event/SafetyEventType;", "getEventType", "()Lcom/amazon/driversafety/telematics/event/SafetyEventType;", "checkForEvent", "Lcom/amazon/driversafety/telematics/event/Event;", "acceleration", "Lcom/amazon/driversafety/telematics/Acceleration;", "speed", "", "filterApplied", "", ViewProps.POSITION, "Lcom/amazon/driversafety/telematics/positioning/Position;", "eventTimeThreshold", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EventRecognizer {

    /* JADX INFO: compiled from: EventRecognizer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Event checkForEvent$default(EventRecognizer eventRecognizer, Acceleration acceleration, double d2, String str, Position position, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkForEvent");
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            position = null;
        }
        return eventRecognizer.checkForEvent(acceleration, d2, str, position);
    }

    Event checkForEvent(Acceleration acceleration, double speed, String filterApplied, Position position);

    double eventTimeThreshold();

    SafetyEventType getEventType();
}
