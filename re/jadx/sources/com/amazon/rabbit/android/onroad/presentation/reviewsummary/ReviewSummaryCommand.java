package com.amazon.rabbit.android.onroad.presentation.reviewsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewSummaryInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryCommand;", "", "<init>", "()V", "Complete", "LaunchDogHazardFeedback", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryCommand$LaunchDogHazardFeedback;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewSummaryCommand {

    /* JADX INFO: compiled from: ReviewSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryCommand;", "action", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryAction;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryAction;)V", "getAction$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryAction;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ReviewSummaryCommand {
        private final ReviewSummaryAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ReviewSummaryAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ReviewSummaryAction reviewSummaryAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reviewSummaryAction = complete.action;
            }
            return complete.copy(reviewSummaryAction);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final ReviewSummaryAction getAction() {
            return this.action;
        }

        public final Complete copy(ReviewSummaryAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Complete(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.action == ((Complete) other).action;
        }

        public final ReviewSummaryAction getAction$RabbitAndroidOnRoad_release() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "Complete(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReviewSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryCommand$LaunchDogHazardFeedback;", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/ReviewSummaryCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchDogHazardFeedback extends ReviewSummaryCommand {
        public static final LaunchDogHazardFeedback INSTANCE = new LaunchDogHazardFeedback();

        private LaunchDogHazardFeedback() {
            super(null);
        }
    }

    private ReviewSummaryCommand() {
    }

    public /* synthetic */ ReviewSummaryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
