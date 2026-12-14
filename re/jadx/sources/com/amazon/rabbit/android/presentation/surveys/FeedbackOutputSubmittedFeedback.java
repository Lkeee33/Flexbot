package com.amazon.rabbit.android.presentation.surveys;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkloadFeedbackStateMachineActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/surveys/FeedbackOutputSubmittedFeedback;", "", "submittedFeedback", "", "Lcom/amazon/rabbit/android/presentation/surveys/FeedbackQuestionAndAnswerList;", "userSkippedSurvey", "", "<init>", "(Ljava/util/List;Z)V", "getSubmittedFeedback", "()Ljava/util/List;", "getUserSkippedSurvey", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class FeedbackOutputSubmittedFeedback {
    private final List<FeedbackQuestionAndAnswerList> submittedFeedback;
    private final boolean userSkippedSurvey;

    public FeedbackOutputSubmittedFeedback(List<FeedbackQuestionAndAnswerList> submittedFeedback, boolean z2) {
        Intrinsics.checkNotNullParameter(submittedFeedback, "submittedFeedback");
        this.submittedFeedback = submittedFeedback;
        this.userSkippedSurvey = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackOutputSubmittedFeedback copy$default(FeedbackOutputSubmittedFeedback feedbackOutputSubmittedFeedback, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = feedbackOutputSubmittedFeedback.submittedFeedback;
        }
        if ((i2 & 2) != 0) {
            z2 = feedbackOutputSubmittedFeedback.userSkippedSurvey;
        }
        return feedbackOutputSubmittedFeedback.copy(list, z2);
    }

    public final List<FeedbackQuestionAndAnswerList> component1() {
        return this.submittedFeedback;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUserSkippedSurvey() {
        return this.userSkippedSurvey;
    }

    public final FeedbackOutputSubmittedFeedback copy(List<FeedbackQuestionAndAnswerList> submittedFeedback, boolean userSkippedSurvey) {
        Intrinsics.checkNotNullParameter(submittedFeedback, "submittedFeedback");
        return new FeedbackOutputSubmittedFeedback(submittedFeedback, userSkippedSurvey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackOutputSubmittedFeedback)) {
            return false;
        }
        FeedbackOutputSubmittedFeedback feedbackOutputSubmittedFeedback = (FeedbackOutputSubmittedFeedback) other;
        return Intrinsics.areEqual(this.submittedFeedback, feedbackOutputSubmittedFeedback.submittedFeedback) && this.userSkippedSurvey == feedbackOutputSubmittedFeedback.userSkippedSurvey;
    }

    public final List<FeedbackQuestionAndAnswerList> getSubmittedFeedback() {
        return this.submittedFeedback;
    }

    public final boolean getUserSkippedSurvey() {
        return this.userSkippedSurvey;
    }

    public int hashCode() {
        return Boolean.hashCode(this.userSkippedSurvey) + (this.submittedFeedback.hashCode() * 31);
    }

    public String toString() {
        return "FeedbackOutputSubmittedFeedback(submittedFeedback=" + this.submittedFeedback + ", userSkippedSurvey=" + this.userSkippedSurvey + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
