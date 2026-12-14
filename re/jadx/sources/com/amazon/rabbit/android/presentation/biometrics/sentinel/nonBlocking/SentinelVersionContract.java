package com.amazon.rabbit.android.presentation.biometrics.sentinel.nonBlocking;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.instructions.InstructionExecutionContext;
import com.amazon.rabbit.instruction.client.kotlin.TakeSelfie;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelNonBlockingBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelVersionContract;", "", "instructionExecutionContext", "Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;", "takeSelfieData", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie;", "executionType", "", "executionVersion", "", "<init>", "(Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie;Ljava/lang/String;D)V", "getInstructionExecutionContext", "()Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;", "getTakeSelfieData", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie;", "getExecutionType", "()Ljava/lang/String;", "getExecutionVersion", "()D", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelVersionContract {
    public static final int $stable = 8;
    private final String executionType;
    private final double executionVersion;
    private final InstructionExecutionContext instructionExecutionContext;
    private final TakeSelfie takeSelfieData;

    public SentinelVersionContract(InstructionExecutionContext instructionExecutionContext, TakeSelfie takeSelfieData, String executionType, double d2) {
        Intrinsics.checkNotNullParameter(instructionExecutionContext, "instructionExecutionContext");
        Intrinsics.checkNotNullParameter(takeSelfieData, "takeSelfieData");
        Intrinsics.checkNotNullParameter(executionType, "executionType");
        this.instructionExecutionContext = instructionExecutionContext;
        this.takeSelfieData = takeSelfieData;
        this.executionType = executionType;
        this.executionVersion = d2;
    }

    public final String getExecutionType() {
        return this.executionType;
    }

    public final double getExecutionVersion() {
        return this.executionVersion;
    }

    public final InstructionExecutionContext getInstructionExecutionContext() {
        return this.instructionExecutionContext;
    }

    public final TakeSelfie getTakeSelfieData() {
        return this.takeSelfieData;
    }
}
