package com.amazon.driversafety.safetyenforcement.enforcement.processors;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DriverSafetyProperParkingEnforcementProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/processors/DriverSafetyProperParkingEnforcementProcessor;", "Lcom/amazon/driversafety/safetyenforcement/enforcement/processors/DriverSafetyEnforcementProcessor;", "parkedSafelyReceiver", "Lkotlin/Function0;", "", "getParkedSafelyReceiver", "()Lkotlin/jvm/functions/Function0;", "setParkedSafelyReceiver", "(Lkotlin/jvm/functions/Function0;)V", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetyProperParkingEnforcementProcessor extends DriverSafetyEnforcementProcessor {
    Function0<Unit> getParkedSafelyReceiver();

    void setParkedSafelyReceiver(Function0<Unit> function0);
}
