package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain.preflight;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessRequest;
import com.amazon.rabbit.platform.messagebus.MessageBusState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MessageBusCheck.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\tR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/domain/preflight/MessageBusCheck;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/domain/preflight/PreflightCheck;", "readinessStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/platform/messagebus/MessageBusState;", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;)V", "validate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessageBusCheck implements PreflightCheck {
    public static final int $stable = 8;
    private final StateFlow<MessageBusState> readinessStateFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public MessageBusCheck(StateFlow<? extends MessageBusState> readinessStateFlow) {
        Intrinsics.checkNotNullParameter(readinessStateFlow, "readinessStateFlow");
        this.readinessStateFlow = readinessStateFlow;
    }

    @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain.preflight.PreflightCheck
    public /* bridge */ LivenessRequest getReportableError() {
        return super.getReportableError();
    }

    @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain.preflight.PreflightCheck
    public Object validate(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(this.readinessStateFlow.getValue() == MessageBusState.CONNECTED);
    }
}
