package com.amazon.flex.rabbit.sentinel.statemachine.states.instructionLoader.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstructionLoaderContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderOutput;", "", "resultType", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/ResultType;", "backendInstructionStatus", "", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/ResultType;Ljava/lang/String;)V", "getResultType", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/ResultType;", "getBackendInstructionStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InstructionLoaderOutput {
    public static final int $stable = 0;
    private final String backendInstructionStatus;
    private final ResultType resultType;

    public InstructionLoaderOutput(ResultType resultType, String str) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        this.resultType = resultType;
        this.backendInstructionStatus = str;
    }

    public static /* synthetic */ InstructionLoaderOutput copy$default(InstructionLoaderOutput instructionLoaderOutput, ResultType resultType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            resultType = instructionLoaderOutput.resultType;
        }
        if ((i2 & 2) != 0) {
            str = instructionLoaderOutput.backendInstructionStatus;
        }
        return instructionLoaderOutput.copy(resultType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultType getResultType() {
        return this.resultType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackendInstructionStatus() {
        return this.backendInstructionStatus;
    }

    public final InstructionLoaderOutput copy(ResultType resultType, String backendInstructionStatus) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        return new InstructionLoaderOutput(resultType, backendInstructionStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstructionLoaderOutput)) {
            return false;
        }
        InstructionLoaderOutput instructionLoaderOutput = (InstructionLoaderOutput) other;
        return this.resultType == instructionLoaderOutput.resultType && Intrinsics.areEqual(this.backendInstructionStatus, instructionLoaderOutput.backendInstructionStatus);
    }

    public final String getBackendInstructionStatus() {
        return this.backendInstructionStatus;
    }

    public final ResultType getResultType() {
        return this.resultType;
    }

    public int hashCode() {
        int iHashCode = this.resultType.hashCode() * 31;
        String str = this.backendInstructionStatus;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "InstructionLoaderOutput(resultType=" + this.resultType + ", backendInstructionStatus=" + this.backendInstructionStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
