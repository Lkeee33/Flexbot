package com.amazon.rabbit.android.dvic.presentation.vsagrounding.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VsaGroundingTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/taskhandler/VsaGroundingTaskHandlerResult;", "", "vsaGroundingResult", "Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/taskhandler/VsaGroundingResult;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/taskhandler/VsaGroundingResult;)V", "getVsaGroundingResult", "()Lcom/amazon/rabbit/android/dvic/presentation/vsagrounding/taskhandler/VsaGroundingResult;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VsaGroundingTaskHandlerResult {
    public static final int $stable = 0;
    private final VsaGroundingResult vsaGroundingResult;

    public VsaGroundingTaskHandlerResult(VsaGroundingResult vsaGroundingResult) {
        Intrinsics.checkNotNullParameter(vsaGroundingResult, "vsaGroundingResult");
        this.vsaGroundingResult = vsaGroundingResult;
    }

    public static /* synthetic */ VsaGroundingTaskHandlerResult copy$default(VsaGroundingTaskHandlerResult vsaGroundingTaskHandlerResult, VsaGroundingResult vsaGroundingResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            vsaGroundingResult = vsaGroundingTaskHandlerResult.vsaGroundingResult;
        }
        return vsaGroundingTaskHandlerResult.copy(vsaGroundingResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VsaGroundingResult getVsaGroundingResult() {
        return this.vsaGroundingResult;
    }

    public final VsaGroundingTaskHandlerResult copy(VsaGroundingResult vsaGroundingResult) {
        Intrinsics.checkNotNullParameter(vsaGroundingResult, "vsaGroundingResult");
        return new VsaGroundingTaskHandlerResult(vsaGroundingResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VsaGroundingTaskHandlerResult) && Intrinsics.areEqual(this.vsaGroundingResult, ((VsaGroundingTaskHandlerResult) other).vsaGroundingResult);
    }

    public final VsaGroundingResult getVsaGroundingResult() {
        return this.vsaGroundingResult;
    }

    public int hashCode() {
        return this.vsaGroundingResult.hashCode();
    }

    public String toString() {
        return "VsaGroundingTaskHandlerResult(vsaGroundingResult=" + this.vsaGroundingResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
