package com.amazon.driversafety.telematics.event;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ParkingSequenceRecognizer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/telematics/event/ParkingSequenceRecognizer;", "Lcom/amazon/driversafety/telematics/event/EventRecognizer;", "checkForEvent", "Lcom/amazon/driversafety/telematics/event/Event;", "gear", "", "parkingBrakeOn", "", "ignitionOff", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/driversafety/telematics/event/SafetyEventType;", "getEventType", "()Lcom/amazon/driversafety/telematics/event/SafetyEventType;", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ParkingSequenceRecognizer extends EventRecognizer {

    /* JADX INFO: compiled from: ParkingSequenceRecognizer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static SafetyEventType getEventType(ParkingSequenceRecognizer parkingSequenceRecognizer) {
            return ParkingSequenceRecognizer.super.getEventType();
        }
    }

    Event checkForEvent(String gear, boolean parkingBrakeOn, boolean ignitionOff);

    @Override // com.amazon.driversafety.telematics.event.EventRecognizer
    default SafetyEventType getEventType() {
        return SafetyEventType.ParkedUnsafe;
    }
}
