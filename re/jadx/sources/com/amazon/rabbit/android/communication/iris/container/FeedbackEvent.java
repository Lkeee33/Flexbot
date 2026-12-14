package com.amazon.rabbit.android.communication.iris.container;

import com.amazon.rabbit.android.communication.iris.models.FeedbackEventData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackContainerInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/container/FeedbackEvent;", "", "<init>", "()V", "SubmittedAnswer", "ToggleAnswer", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackEvent$SubmittedAnswer;", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackEvent$ToggleAnswer;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FeedbackEvent {

    /* JADX INFO: compiled from: FeedbackContainerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/container/FeedbackEvent$SubmittedAnswer;", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackEvent;", "feedbackEventData", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;)V", "getFeedbackEventData", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubmittedAnswer extends FeedbackEvent {
        private final FeedbackEventData feedbackEventData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubmittedAnswer(FeedbackEventData feedbackEventData) {
            super(null);
            Intrinsics.checkNotNullParameter(feedbackEventData, "feedbackEventData");
            this.feedbackEventData = feedbackEventData;
        }

        public static /* synthetic */ SubmittedAnswer copy$default(SubmittedAnswer submittedAnswer, FeedbackEventData feedbackEventData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                feedbackEventData = submittedAnswer.feedbackEventData;
            }
            return submittedAnswer.copy(feedbackEventData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FeedbackEventData getFeedbackEventData() {
            return this.feedbackEventData;
        }

        public final SubmittedAnswer copy(FeedbackEventData feedbackEventData) {
            Intrinsics.checkNotNullParameter(feedbackEventData, "feedbackEventData");
            return new SubmittedAnswer(feedbackEventData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubmittedAnswer) && Intrinsics.areEqual(this.feedbackEventData, ((SubmittedAnswer) other).feedbackEventData);
        }

        public final FeedbackEventData getFeedbackEventData() {
            return this.feedbackEventData;
        }

        public int hashCode() {
            return this.feedbackEventData.hashCode();
        }

        public String toString() {
            return "SubmittedAnswer(feedbackEventData=" + this.feedbackEventData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FeedbackContainerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/container/FeedbackEvent$ToggleAnswer;", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackEvent;", "feedbackEventData", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;)V", "getFeedbackEventData", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToggleAnswer extends FeedbackEvent {
        private final FeedbackEventData feedbackEventData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleAnswer(FeedbackEventData feedbackEventData) {
            super(null);
            Intrinsics.checkNotNullParameter(feedbackEventData, "feedbackEventData");
            this.feedbackEventData = feedbackEventData;
        }

        public static /* synthetic */ ToggleAnswer copy$default(ToggleAnswer toggleAnswer, FeedbackEventData feedbackEventData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                feedbackEventData = toggleAnswer.feedbackEventData;
            }
            return toggleAnswer.copy(feedbackEventData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FeedbackEventData getFeedbackEventData() {
            return this.feedbackEventData;
        }

        public final ToggleAnswer copy(FeedbackEventData feedbackEventData) {
            Intrinsics.checkNotNullParameter(feedbackEventData, "feedbackEventData");
            return new ToggleAnswer(feedbackEventData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToggleAnswer) && Intrinsics.areEqual(this.feedbackEventData, ((ToggleAnswer) other).feedbackEventData);
        }

        public final FeedbackEventData getFeedbackEventData() {
            return this.feedbackEventData;
        }

        public int hashCode() {
            return this.feedbackEventData.hashCode();
        }

        public String toString() {
            return "ToggleAnswer(feedbackEventData=" + this.feedbackEventData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private FeedbackEvent() {
    }

    public /* synthetic */ FeedbackEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
