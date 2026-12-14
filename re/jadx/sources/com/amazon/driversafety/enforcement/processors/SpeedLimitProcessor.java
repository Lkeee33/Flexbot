package com.amazon.driversafety.enforcement.processors;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: SpeedLimitProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R(\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003j\u0004\u0018\u0001`\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\t¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/enforcement/processors/SpeedLimitProcessor;", "", "speedLimitProducer", "Lkotlin/Function0;", "", "Lcom/amazon/driversafety/enforcement/processors/SpeedLimitClosure;", "getSpeedLimitProducer", "()Lkotlin/jvm/functions/Function0;", "setSpeedLimitProducer", "(Lkotlin/jvm/functions/Function0;)V", "speedingEndedReceiver", "", "Lcom/amazon/driversafety/enforcement/processors/SpeedingEndedClosure;", "getSpeedingEndedReceiver", "setSpeedingEndedReceiver", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SpeedLimitProcessor {
    Function0<Double> getSpeedLimitProducer();

    Function0<Unit> getSpeedingEndedReceiver();

    void setSpeedLimitProducer(Function0<Double> function0);

    void setSpeedingEndedReceiver(Function0<Unit> function0);
}
