package com.amazon.rabbit.android.keyforbusiness.feedback.api.gate;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AmazonAccessFeedbackGate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/AmazonAccessFeedbackGate;", "", "feedbackStatus", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus;", "getFeedbackStatus", "()Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus;", "isEligibleForFeedback", "", "isDeviceAvailable", "Lkotlin/Function0;", "RabbitSecureAccessFeedbackApi-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AmazonAccessFeedbackGate {
    FeedbackStatus getFeedbackStatus();

    boolean isEligibleForFeedback(Function0<Boolean> isDeviceAvailable);
}
