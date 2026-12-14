package com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosCommand;", "", "<init>", "()V", "CompleteReviewAllPhotosTask", "Failed", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosCommand$CompleteReviewAllPhotosTask;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosCommand$Failed;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewAllPhotosCommand {

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosCommand$CompleteReviewAllPhotosTask;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosCommand;", "reviewAllPhotosResult", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosResult;", "<init>", "(Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosResult;)V", "getReviewAllPhotosResult$RabbitAndroidQuestionVerification_release", "()Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosResult;", "component1", "component1$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CompleteReviewAllPhotosTask extends ReviewAllPhotosCommand {
        private final ReviewAllPhotosResult reviewAllPhotosResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CompleteReviewAllPhotosTask(ReviewAllPhotosResult reviewAllPhotosResult) {
            super(null);
            Intrinsics.checkNotNullParameter(reviewAllPhotosResult, "reviewAllPhotosResult");
            this.reviewAllPhotosResult = reviewAllPhotosResult;
        }

        public static /* synthetic */ CompleteReviewAllPhotosTask copy$default(CompleteReviewAllPhotosTask completeReviewAllPhotosTask, ReviewAllPhotosResult reviewAllPhotosResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reviewAllPhotosResult = completeReviewAllPhotosTask.reviewAllPhotosResult;
            }
            return completeReviewAllPhotosTask.copy(reviewAllPhotosResult);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
        public final ReviewAllPhotosResult getReviewAllPhotosResult() {
            return this.reviewAllPhotosResult;
        }

        public final CompleteReviewAllPhotosTask copy(ReviewAllPhotosResult reviewAllPhotosResult) {
            Intrinsics.checkNotNullParameter(reviewAllPhotosResult, "reviewAllPhotosResult");
            return new CompleteReviewAllPhotosTask(reviewAllPhotosResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CompleteReviewAllPhotosTask) && Intrinsics.areEqual(this.reviewAllPhotosResult, ((CompleteReviewAllPhotosTask) other).reviewAllPhotosResult);
        }

        public final ReviewAllPhotosResult getReviewAllPhotosResult$RabbitAndroidQuestionVerification_release() {
            return this.reviewAllPhotosResult;
        }

        public int hashCode() {
            return this.reviewAllPhotosResult.hashCode();
        }

        public String toString() {
            return "CompleteReviewAllPhotosTask(reviewAllPhotosResult=" + this.reviewAllPhotosResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosCommand$Failed;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed extends ReviewAllPhotosCommand {
        public static final Failed INSTANCE = new Failed();

        private Failed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Failed);
        }

        public int hashCode() {
            return -1529913144;
        }

        public String toString() {
            return "Failed";
        }
    }

    private ReviewAllPhotosCommand() {
    }

    public /* synthetic */ ReviewAllPhotosCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
