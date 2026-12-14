package com.amazon.driversafety.safetyenforcement.enforcement.processors;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DriverSafetySpeedingEnforcementProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&J\u0017\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u000eR \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/processors/DriverSafetySpeedingEnforcementProcessor;", "Lcom/amazon/driversafety/safetyenforcement/enforcement/processors/DriverSafetyEnforcementProcessor;", "speedingEndedReceiver", "Lkotlin/Function0;", "", "getSpeedingEndedReceiver", "()Lkotlin/jvm/functions/Function0;", "setSpeedingEndedReceiver", "(Lkotlin/jvm/functions/Function0;)V", "vehicleSpeedUpdated", "speed", "", "speedLimitUpdated", "speedLimit", "(Ljava/lang/Double;)V", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetySpeedingEnforcementProcessor extends DriverSafetyEnforcementProcessor {
    Function0<Unit> getSpeedingEndedReceiver();

    void setSpeedingEndedReceiver(Function0<Unit> function0);

    void speedLimitUpdated(Double speedLimit);

    void vehicleSpeedUpdated(double speed);
}
