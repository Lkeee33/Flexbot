package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.domain.preflight;

import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PreflightCheck.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/domain/preflight/PreflightCheck;", "", "validate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportableError", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "getReportableError", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PreflightCheck {

    /* JADX INFO: compiled from: PreflightCheck.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static LivenessRequest getReportableError(PreflightCheck preflightCheck) {
            return PreflightCheck.super.getReportableError();
        }
    }

    default LivenessRequest getReportableError() {
        return null;
    }

    Object validate(Continuation<? super Boolean> continuation);
}
