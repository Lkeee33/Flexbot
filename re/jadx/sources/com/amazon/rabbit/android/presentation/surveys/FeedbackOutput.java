package com.amazon.rabbit.android.presentation.surveys;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkloadFeedbackStateMachineActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/surveys/FeedbackOutput;", "", "aspectResult", "Lcom/amazon/rabbit/android/presentation/surveys/FeedbackOutputResponsesInput;", "<init>", "(Lcom/amazon/rabbit/android/presentation/surveys/FeedbackOutputResponsesInput;)V", "getAspectResult", "()Lcom/amazon/rabbit/android/presentation/surveys/FeedbackOutputResponsesInput;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class FeedbackOutput {
    private final FeedbackOutputResponsesInput aspectResult;

    public FeedbackOutput(FeedbackOutputResponsesInput aspectResult) {
        Intrinsics.checkNotNullParameter(aspectResult, "aspectResult");
        this.aspectResult = aspectResult;
    }

    public static /* synthetic */ FeedbackOutput copy$default(FeedbackOutput feedbackOutput, FeedbackOutputResponsesInput feedbackOutputResponsesInput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            feedbackOutputResponsesInput = feedbackOutput.aspectResult;
        }
        return feedbackOutput.copy(feedbackOutputResponsesInput);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FeedbackOutputResponsesInput getAspectResult() {
        return this.aspectResult;
    }

    public final FeedbackOutput copy(FeedbackOutputResponsesInput aspectResult) {
        Intrinsics.checkNotNullParameter(aspectResult, "aspectResult");
        return new FeedbackOutput(aspectResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FeedbackOutput) && Intrinsics.areEqual(this.aspectResult, ((FeedbackOutput) other).aspectResult);
    }

    public final FeedbackOutputResponsesInput getAspectResult() {
        return this.aspectResult;
    }

    public int hashCode() {
        return this.aspectResult.hashCode();
    }

    public String toString() {
        return "FeedbackOutput(aspectResult=" + this.aspectResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
