package com.amazon.feedback.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryInstructionFeedbackOutput.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/feedback/models/DeliveryInstructionFeedbackOutput;", "", "aspectResult", "Lcom/amazon/feedback/models/DeliveryInstructionFeedbackResponsesInput;", "<init>", "(Lcom/amazon/feedback/models/DeliveryInstructionFeedbackResponsesInput;)V", "getAspectResult", "()Lcom/amazon/feedback/models/DeliveryInstructionFeedbackResponsesInput;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryInstructionFeedbackOutput {
    private final DeliveryInstructionFeedbackResponsesInput aspectResult;

    public DeliveryInstructionFeedbackOutput(DeliveryInstructionFeedbackResponsesInput aspectResult) {
        Intrinsics.checkNotNullParameter(aspectResult, "aspectResult");
        this.aspectResult = aspectResult;
    }

    public static /* synthetic */ DeliveryInstructionFeedbackOutput copy$default(DeliveryInstructionFeedbackOutput deliveryInstructionFeedbackOutput, DeliveryInstructionFeedbackResponsesInput deliveryInstructionFeedbackResponsesInput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            deliveryInstructionFeedbackResponsesInput = deliveryInstructionFeedbackOutput.aspectResult;
        }
        return deliveryInstructionFeedbackOutput.copy(deliveryInstructionFeedbackResponsesInput);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeliveryInstructionFeedbackResponsesInput getAspectResult() {
        return this.aspectResult;
    }

    public final DeliveryInstructionFeedbackOutput copy(DeliveryInstructionFeedbackResponsesInput aspectResult) {
        Intrinsics.checkNotNullParameter(aspectResult, "aspectResult");
        return new DeliveryInstructionFeedbackOutput(aspectResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeliveryInstructionFeedbackOutput) && Intrinsics.areEqual(this.aspectResult, ((DeliveryInstructionFeedbackOutput) other).aspectResult);
    }

    public final DeliveryInstructionFeedbackResponsesInput getAspectResult() {
        return this.aspectResult;
    }

    public int hashCode() {
        return this.aspectResult.hashCode();
    }

    public String toString() {
        return "DeliveryInstructionFeedbackOutput(aspectResult=" + this.aspectResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
