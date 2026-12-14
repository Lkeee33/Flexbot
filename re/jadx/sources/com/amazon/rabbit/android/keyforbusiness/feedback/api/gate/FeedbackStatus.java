package com.amazon.rabbit.android.keyforbusiness.feedback.api.gate;

import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: AmazonAccessFeedbackGate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus;", "", BucketLifecycleConfiguration.DISABLED, "Enabled", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus$Disabled;", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus$Enabled;", "RabbitSecureAccessFeedbackApi-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeedbackStatus {

    /* JADX INFO: compiled from: AmazonAccessFeedbackGate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus$Disabled;", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessFeedbackApi-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Disabled implements FeedbackStatus {
        public static final Disabled INSTANCE = new Disabled();

        private Disabled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disabled);
        }

        public int hashCode() {
            return 1347670559;
        }

        public String toString() {
            return BucketLifecycleConfiguration.DISABLED;
        }
    }

    /* JADX INFO: compiled from: AmazonAccessFeedbackGate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus$Enabled;", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/gate/FeedbackStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessFeedbackApi-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Enabled implements FeedbackStatus {
        public static final Enabled INSTANCE = new Enabled();

        private Enabled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Enabled);
        }

        public int hashCode() {
            return 1473180478;
        }

        public String toString() {
            return "Enabled";
        }
    }
}
