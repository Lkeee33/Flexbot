package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.scanvin.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.presentation.dvicscanvin.entervinstatemachine.taskhandler.EnterVINStateMachineResult;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICScanVINTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/taskhandler/DVICScanVINInput;", "", "enterVINResult", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/taskhandler/EnterVINStateMachineResult;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/taskhandler/EnterVINStateMachineResult;)V", "getEnterVINResult", "()Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/taskhandler/EnterVINStateMachineResult;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DVICScanVINInput {
    public static final int $stable = 0;
    private final EnterVINStateMachineResult enterVINResult;

    public DVICScanVINInput(EnterVINStateMachineResult enterVINStateMachineResult) {
        this.enterVINResult = enterVINStateMachineResult;
    }

    public static /* synthetic */ DVICScanVINInput copy$default(DVICScanVINInput dVICScanVINInput, EnterVINStateMachineResult enterVINStateMachineResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            enterVINStateMachineResult = dVICScanVINInput.enterVINResult;
        }
        return dVICScanVINInput.copy(enterVINStateMachineResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EnterVINStateMachineResult getEnterVINResult() {
        return this.enterVINResult;
    }

    public final DVICScanVINInput copy(EnterVINStateMachineResult enterVINResult) {
        return new DVICScanVINInput(enterVINResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DVICScanVINInput) && Intrinsics.areEqual(this.enterVINResult, ((DVICScanVINInput) other).enterVINResult);
    }

    public final EnterVINStateMachineResult getEnterVINResult() {
        return this.enterVINResult;
    }

    public int hashCode() {
        EnterVINStateMachineResult enterVINStateMachineResult = this.enterVINResult;
        if (enterVINStateMachineResult == null) {
            return 0;
        }
        return enterVINStateMachineResult.hashCode();
    }

    public String toString() {
        return "DVICScanVINInput(enterVINResult=" + this.enterVINResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
