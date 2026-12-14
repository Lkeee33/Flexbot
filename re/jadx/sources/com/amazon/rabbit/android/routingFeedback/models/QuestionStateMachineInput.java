package com.amazon.rabbit.android.routingFeedback.models;

import com.amazon.rabbit.android.communication.iris.models.FeedbackData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackDataModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/models/QuestionStateMachineInput;", "", "featureSpecificData", "Lcom/amazon/rabbit/android/routingFeedback/models/FeedbackQuestionSpecificData;", "feedbackData", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;", "<init>", "(Lcom/amazon/rabbit/android/routingFeedback/models/FeedbackQuestionSpecificData;Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;)V", "getFeatureSpecificData", "()Lcom/amazon/rabbit/android/routingFeedback/models/FeedbackQuestionSpecificData;", "setFeatureSpecificData", "(Lcom/amazon/rabbit/android/routingFeedback/models/FeedbackQuestionSpecificData;)V", "getFeedbackData", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionStateMachineInput {
    private FeedbackQuestionSpecificData featureSpecificData;
    private final FeedbackData feedbackData;

    public QuestionStateMachineInput(FeedbackQuestionSpecificData feedbackQuestionSpecificData, FeedbackData feedbackData) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        this.featureSpecificData = feedbackQuestionSpecificData;
        this.feedbackData = feedbackData;
    }

    public static /* synthetic */ QuestionStateMachineInput copy$default(QuestionStateMachineInput questionStateMachineInput, FeedbackQuestionSpecificData feedbackQuestionSpecificData, FeedbackData feedbackData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            feedbackQuestionSpecificData = questionStateMachineInput.featureSpecificData;
        }
        if ((i2 & 2) != 0) {
            feedbackData = questionStateMachineInput.feedbackData;
        }
        return questionStateMachineInput.copy(feedbackQuestionSpecificData, feedbackData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FeedbackQuestionSpecificData getFeatureSpecificData() {
        return this.featureSpecificData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeedbackData getFeedbackData() {
        return this.feedbackData;
    }

    public final QuestionStateMachineInput copy(FeedbackQuestionSpecificData featureSpecificData, FeedbackData feedbackData) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        return new QuestionStateMachineInput(featureSpecificData, feedbackData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionStateMachineInput)) {
            return false;
        }
        QuestionStateMachineInput questionStateMachineInput = (QuestionStateMachineInput) other;
        return Intrinsics.areEqual(this.featureSpecificData, questionStateMachineInput.featureSpecificData) && Intrinsics.areEqual(this.feedbackData, questionStateMachineInput.feedbackData);
    }

    public final FeedbackQuestionSpecificData getFeatureSpecificData() {
        return this.featureSpecificData;
    }

    public final FeedbackData getFeedbackData() {
        return this.feedbackData;
    }

    public int hashCode() {
        FeedbackQuestionSpecificData feedbackQuestionSpecificData = this.featureSpecificData;
        return this.feedbackData.hashCode() + ((feedbackQuestionSpecificData == null ? 0 : feedbackQuestionSpecificData.hashCode()) * 31);
    }

    public final void setFeatureSpecificData(FeedbackQuestionSpecificData feedbackQuestionSpecificData) {
        this.featureSpecificData = feedbackQuestionSpecificData;
    }

    public String toString() {
        return "QuestionStateMachineInput(featureSpecificData=" + this.featureSpecificData + ", feedbackData=" + this.feedbackData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
