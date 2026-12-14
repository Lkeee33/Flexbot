package com.amazon.rabbit.android.routingFeedback.brics.feedbackIngress;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FeedbackIngressCardInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardCommand;", "", "<init>", "()V", "SubmitPositiveFeedback", "SubmitNegativeFeedback", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardCommand$SubmitNegativeFeedback;", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardCommand$SubmitPositiveFeedback;", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FeedbackIngressCardCommand {

    /* JADX INFO: compiled from: FeedbackIngressCardInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardCommand$SubmitNegativeFeedback;", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardCommand;", "isPositiveButtonToggleOn", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubmitNegativeFeedback extends FeedbackIngressCardCommand {
        private final boolean isPositiveButtonToggleOn;

        public SubmitNegativeFeedback(boolean z2) {
            super(null);
            this.isPositiveButtonToggleOn = z2;
        }

        public static /* synthetic */ SubmitNegativeFeedback copy$default(SubmitNegativeFeedback submitNegativeFeedback, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = submitNegativeFeedback.isPositiveButtonToggleOn;
            }
            return submitNegativeFeedback.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsPositiveButtonToggleOn() {
            return this.isPositiveButtonToggleOn;
        }

        public final SubmitNegativeFeedback copy(boolean isPositiveButtonToggleOn) {
            return new SubmitNegativeFeedback(isPositiveButtonToggleOn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubmitNegativeFeedback) && this.isPositiveButtonToggleOn == ((SubmitNegativeFeedback) other).isPositiveButtonToggleOn;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPositiveButtonToggleOn);
        }

        public final boolean isPositiveButtonToggleOn() {
            return this.isPositiveButtonToggleOn;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("SubmitNegativeFeedback(isPositiveButtonToggleOn=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isPositiveButtonToggleOn);
        }
    }

    /* JADX INFO: compiled from: FeedbackIngressCardInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardCommand$SubmitPositiveFeedback;", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardCommand;", "isToggleOn", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubmitPositiveFeedback extends FeedbackIngressCardCommand {
        private final boolean isToggleOn;

        public SubmitPositiveFeedback(boolean z2) {
            super(null);
            this.isToggleOn = z2;
        }

        public static /* synthetic */ SubmitPositiveFeedback copy$default(SubmitPositiveFeedback submitPositiveFeedback, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = submitPositiveFeedback.isToggleOn;
            }
            return submitPositiveFeedback.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsToggleOn() {
            return this.isToggleOn;
        }

        public final SubmitPositiveFeedback copy(boolean isToggleOn) {
            return new SubmitPositiveFeedback(isToggleOn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubmitPositiveFeedback) && this.isToggleOn == ((SubmitPositiveFeedback) other).isToggleOn;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isToggleOn);
        }

        public final boolean isToggleOn() {
            return this.isToggleOn;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("SubmitPositiveFeedback(isToggleOn=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isToggleOn);
        }
    }

    private FeedbackIngressCardCommand() {
    }

    public /* synthetic */ FeedbackIngressCardCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
