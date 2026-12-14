package com.amazon.driversafety.enforcement.manager;

import com.amazon.driversafety.enforcement.models.Enforcement;
import com.amazon.driversafety.enforcement.processors.EnforcementProcessor;
import com.amazon.driversafety.enforcement.processors.SpeedLimitProcessor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: MockEnforcementManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R.\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0004\u0018\u0001`\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fj\u0004\u0018\u0001`\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fj\u0004\u0018\u0001`\u0017X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/amazon/driversafety/enforcement/manager/MockEnforcementProcessor;", "Lcom/amazon/driversafety/enforcement/processors/EnforcementProcessor;", "Lcom/amazon/driversafety/enforcement/processors/SpeedLimitProcessor;", "<init>", "()V", "enforcementReceiver", "Lkotlin/Function1;", "Lcom/amazon/driversafety/enforcement/models/Enforcement;", "", "Lcom/amazon/driversafety/enforcement/processors/EnforcementClosure;", "getEnforcementReceiver", "()Lkotlin/jvm/functions/Function1;", "setEnforcementReceiver", "(Lkotlin/jvm/functions/Function1;)V", "speedLimitProducer", "Lkotlin/Function0;", "", "Lcom/amazon/driversafety/enforcement/processors/SpeedLimitClosure;", "getSpeedLimitProducer", "()Lkotlin/jvm/functions/Function0;", "setSpeedLimitProducer", "(Lkotlin/jvm/functions/Function0;)V", "speedingEndedReceiver", "Lcom/amazon/driversafety/enforcement/processors/SpeedingEndedClosure;", "getSpeedingEndedReceiver", "setSpeedingEndedReceiver", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockEnforcementProcessor implements EnforcementProcessor, SpeedLimitProcessor {
    private Function1<? super Enforcement, Unit> enforcementReceiver;
    private Function0<Double> speedLimitProducer;
    private Function0<Unit> speedingEndedReceiver;

    @Override // com.amazon.driversafety.enforcement.processors.EnforcementProcessor
    public Function1<Enforcement, Unit> getEnforcementReceiver() {
        return this.enforcementReceiver;
    }

    @Override // com.amazon.driversafety.enforcement.processors.SpeedLimitProcessor
    public Function0<Double> getSpeedLimitProducer() {
        return this.speedLimitProducer;
    }

    @Override // com.amazon.driversafety.enforcement.processors.SpeedLimitProcessor
    public Function0<Unit> getSpeedingEndedReceiver() {
        return this.speedingEndedReceiver;
    }

    @Override // com.amazon.driversafety.enforcement.processors.EnforcementProcessor
    public void setEnforcementReceiver(Function1<? super Enforcement, Unit> function1) {
        this.enforcementReceiver = function1;
    }

    @Override // com.amazon.driversafety.enforcement.processors.SpeedLimitProcessor
    public void setSpeedLimitProducer(Function0<Double> function0) {
        this.speedLimitProducer = function0;
    }

    @Override // com.amazon.driversafety.enforcement.processors.SpeedLimitProcessor
    public void setSpeedingEndedReceiver(Function0<Unit> function0) {
        this.speedingEndedReceiver = function0;
    }
}
