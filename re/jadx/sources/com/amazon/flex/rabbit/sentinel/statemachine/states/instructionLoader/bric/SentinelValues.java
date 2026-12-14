package com.amazon.flex.rabbit.sentinel.statemachine.states.instructionLoader.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.statemachine.tools.SentinelSMStatusType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstructionLoaderRouter.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/SentinelValues;", "", "status", "Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "verificationId", "", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;Ljava/lang/String;)V", "getStatus", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "getVerificationId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SentinelValues {
    public static final int $stable = 0;
    private final SentinelSMStatusType.InstructionStatus status;
    private final String verificationId;

    public SentinelValues(SentinelSMStatusType.InstructionStatus instructionStatus, String str) {
        this.status = instructionStatus;
        this.verificationId = str;
    }

    public static /* synthetic */ SentinelValues copy$default(SentinelValues sentinelValues, SentinelSMStatusType.InstructionStatus instructionStatus, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            instructionStatus = sentinelValues.status;
        }
        if ((i2 & 2) != 0) {
            str = sentinelValues.verificationId;
        }
        return sentinelValues.copy(instructionStatus, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SentinelSMStatusType.InstructionStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVerificationId() {
        return this.verificationId;
    }

    public final SentinelValues copy(SentinelSMStatusType.InstructionStatus status, String verificationId) {
        return new SentinelValues(status, verificationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentinelValues)) {
            return false;
        }
        SentinelValues sentinelValues = (SentinelValues) other;
        return this.status == sentinelValues.status && Intrinsics.areEqual(this.verificationId, sentinelValues.verificationId);
    }

    public final SentinelSMStatusType.InstructionStatus getStatus() {
        return this.status;
    }

    public final String getVerificationId() {
        return this.verificationId;
    }

    public int hashCode() {
        SentinelSMStatusType.InstructionStatus instructionStatus = this.status;
        int iHashCode = (instructionStatus == null ? 0 : instructionStatus.hashCode()) * 31;
        String str = this.verificationId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SentinelValues(status=" + this.status + ", verificationId=" + this.verificationId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
