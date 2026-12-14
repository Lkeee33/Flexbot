package com.amazon.rabbit.android.routingFeedback.brics.feedbackIngress;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackIngressCardContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardContract;", "", "positiveButtonConfig", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressButtonConfig;", "negativeButtonConfig", "delegate", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardDelegate;", "questions", "", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/Question;", "hostScreenTag", "", "<init>", "(Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressButtonConfig;Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressButtonConfig;Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardDelegate;Ljava/util/List;Ljava/lang/String;)V", "getPositiveButtonConfig", "()Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressButtonConfig;", "getNegativeButtonConfig", "getDelegate", "()Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardDelegate;", "setDelegate", "(Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressCardDelegate;)V", "getQuestions", "()Ljava/util/List;", "setQuestions", "(Ljava/util/List;)V", "getHostScreenTag", "()Ljava/lang/String;", "setHostScreenTag", "(Ljava/lang/String;)V", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeedbackIngressCardContract {
    private FeedbackIngressCardDelegate delegate;
    private String hostScreenTag;
    private final FeedbackIngressButtonConfig negativeButtonConfig;
    private final FeedbackIngressButtonConfig positiveButtonConfig;
    private List<Question> questions;

    public FeedbackIngressCardContract(FeedbackIngressButtonConfig positiveButtonConfig, FeedbackIngressButtonConfig negativeButtonConfig, FeedbackIngressCardDelegate feedbackIngressCardDelegate, List<Question> list, String str) {
        Intrinsics.checkNotNullParameter(positiveButtonConfig, "positiveButtonConfig");
        Intrinsics.checkNotNullParameter(negativeButtonConfig, "negativeButtonConfig");
        this.positiveButtonConfig = positiveButtonConfig;
        this.negativeButtonConfig = negativeButtonConfig;
        this.delegate = feedbackIngressCardDelegate;
        this.questions = list;
        this.hostScreenTag = str;
    }

    public /* synthetic */ FeedbackIngressCardContract(FeedbackIngressButtonConfig feedbackIngressButtonConfig, FeedbackIngressButtonConfig feedbackIngressButtonConfig2, FeedbackIngressCardDelegate feedbackIngressCardDelegate, List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(feedbackIngressButtonConfig, feedbackIngressButtonConfig2, feedbackIngressCardDelegate, list, (i2 & 16) != 0 ? null : str);
    }

    public final FeedbackIngressCardDelegate getDelegate() {
        return this.delegate;
    }

    public final String getHostScreenTag() {
        return this.hostScreenTag;
    }

    public final FeedbackIngressButtonConfig getNegativeButtonConfig() {
        return this.negativeButtonConfig;
    }

    public final FeedbackIngressButtonConfig getPositiveButtonConfig() {
        return this.positiveButtonConfig;
    }

    public final List<Question> getQuestions() {
        return this.questions;
    }

    public final void setDelegate(FeedbackIngressCardDelegate feedbackIngressCardDelegate) {
        this.delegate = feedbackIngressCardDelegate;
    }

    public final void setHostScreenTag(String str) {
        this.hostScreenTag = str;
    }

    public final void setQuestions(List<Question> list) {
        this.questions = list;
    }
}
