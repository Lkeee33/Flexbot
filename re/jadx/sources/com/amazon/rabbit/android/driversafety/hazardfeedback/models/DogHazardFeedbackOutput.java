package com.amazon.rabbit.android.driversafety.hazardfeedback.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DogHazardFeedbackOutput.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardfeedback/models/DogHazardFeedbackOutput;", "", "aspectResult", "Lcom/amazon/rabbit/android/driversafety/hazardfeedback/models/DogHazardFeedbackResponsesInput;", "<init>", "(Lcom/amazon/rabbit/android/driversafety/hazardfeedback/models/DogHazardFeedbackResponsesInput;)V", "getAspectResult", "()Lcom/amazon/rabbit/android/driversafety/hazardfeedback/models/DogHazardFeedbackResponsesInput;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DogHazardFeedbackOutput {
    private final DogHazardFeedbackResponsesInput aspectResult;

    public DogHazardFeedbackOutput(DogHazardFeedbackResponsesInput aspectResult) {
        Intrinsics.checkNotNullParameter(aspectResult, "aspectResult");
        this.aspectResult = aspectResult;
    }

    public static /* synthetic */ DogHazardFeedbackOutput copy$default(DogHazardFeedbackOutput dogHazardFeedbackOutput, DogHazardFeedbackResponsesInput dogHazardFeedbackResponsesInput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dogHazardFeedbackResponsesInput = dogHazardFeedbackOutput.aspectResult;
        }
        return dogHazardFeedbackOutput.copy(dogHazardFeedbackResponsesInput);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DogHazardFeedbackResponsesInput getAspectResult() {
        return this.aspectResult;
    }

    public final DogHazardFeedbackOutput copy(DogHazardFeedbackResponsesInput aspectResult) {
        Intrinsics.checkNotNullParameter(aspectResult, "aspectResult");
        return new DogHazardFeedbackOutput(aspectResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DogHazardFeedbackOutput) && Intrinsics.areEqual(this.aspectResult, ((DogHazardFeedbackOutput) other).aspectResult);
    }

    public final DogHazardFeedbackResponsesInput getAspectResult() {
        return this.aspectResult;
    }

    public int hashCode() {
        return this.aspectResult.hashCode();
    }

    public String toString() {
        return "DogHazardFeedbackOutput(aspectResult=" + this.aspectResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
