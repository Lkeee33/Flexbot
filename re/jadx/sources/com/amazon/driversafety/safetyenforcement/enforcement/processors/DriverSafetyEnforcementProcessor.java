package com.amazon.driversafety.safetyenforcement.enforcement.processors;

import com.amazon.driversafety.safetyenforcement.enforcement.DriverSafetyEnforcement;
import com.amazon.driversafety.telematics.event.EventContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DriverSafetyEnforcementProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&R&\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/processors/DriverSafetyEnforcementProcessor;", "", "enforcementReceiver", "Lkotlin/Function1;", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;", "", "getEnforcementReceiver", "()Lkotlin/jvm/functions/Function1;", "setEnforcementReceiver", "(Lkotlin/jvm/functions/Function1;)V", "receiveEvent", "eventContext", "Lcom/amazon/driversafety/telematics/event/EventContext;", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetyEnforcementProcessor {
    Function1<DriverSafetyEnforcement, Unit> getEnforcementReceiver();

    void receiveEvent(EventContext eventContext);

    void setEnforcementReceiver(Function1<? super DriverSafetyEnforcement, Unit> function1);
}
