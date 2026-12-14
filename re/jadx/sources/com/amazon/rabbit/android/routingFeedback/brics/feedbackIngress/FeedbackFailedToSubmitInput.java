package com.amazon.rabbit.android.routingFeedback.brics.feedbackIngress;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FeedbackIngressCardRouter.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackFailedToSubmitInput;", "", "unableToSubmit", "", "<init>", "(Z)V", "getUnableToSubmit", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackFailedToSubmitInput {

    @SerializedName("unableToSubmit")
    private final boolean unableToSubmit;

    public FeedbackFailedToSubmitInput() {
        this(false, 1, null);
    }

    public FeedbackFailedToSubmitInput(boolean z2) {
        this.unableToSubmit = z2;
    }

    public /* synthetic */ FeedbackFailedToSubmitInput(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2);
    }

    public static /* synthetic */ FeedbackFailedToSubmitInput copy$default(FeedbackFailedToSubmitInput feedbackFailedToSubmitInput, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = feedbackFailedToSubmitInput.unableToSubmit;
        }
        return feedbackFailedToSubmitInput.copy(z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUnableToSubmit() {
        return this.unableToSubmit;
    }

    public final FeedbackFailedToSubmitInput copy(boolean unableToSubmit) {
        return new FeedbackFailedToSubmitInput(unableToSubmit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FeedbackFailedToSubmitInput) && this.unableToSubmit == ((FeedbackFailedToSubmitInput) other).unableToSubmit;
    }

    public final boolean getUnableToSubmit() {
        return this.unableToSubmit;
    }

    public int hashCode() {
        return Boolean.hashCode(this.unableToSubmit);
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("FeedbackFailedToSubmitInput(unableToSubmit=", CrashDetailKeys.CLOSED_PARENTHESIS, this.unableToSubmit);
    }
}
