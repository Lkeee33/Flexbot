package com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewAllPhotosContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosResult;", "", "action", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosAction;", "photoId", "", "<init>", "(Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosAction;Ljava/lang/String;)V", "getAction$RabbitAndroidQuestionVerification_release", "()Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosAction;", "getPhotoId$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReviewAllPhotosResult {
    private final ReviewAllPhotosAction action;
    private final String photoId;

    public ReviewAllPhotosResult(ReviewAllPhotosAction action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.photoId = str;
    }

    public /* synthetic */ ReviewAllPhotosResult(ReviewAllPhotosAction reviewAllPhotosAction, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(reviewAllPhotosAction, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ReviewAllPhotosResult copy$default(ReviewAllPhotosResult reviewAllPhotosResult, ReviewAllPhotosAction reviewAllPhotosAction, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            reviewAllPhotosAction = reviewAllPhotosResult.action;
        }
        if ((i2 & 2) != 0) {
            str = reviewAllPhotosResult.photoId;
        }
        return reviewAllPhotosResult.copy(reviewAllPhotosAction, str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final ReviewAllPhotosAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    public final ReviewAllPhotosResult copy(ReviewAllPhotosAction action, String photoId) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new ReviewAllPhotosResult(action, photoId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewAllPhotosResult)) {
            return false;
        }
        ReviewAllPhotosResult reviewAllPhotosResult = (ReviewAllPhotosResult) other;
        return this.action == reviewAllPhotosResult.action && Intrinsics.areEqual(this.photoId, reviewAllPhotosResult.photoId);
    }

    public final ReviewAllPhotosAction getAction$RabbitAndroidQuestionVerification_release() {
        return this.action;
    }

    public final String getPhotoId$RabbitAndroidQuestionVerification_release() {
        return this.photoId;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        String str = this.photoId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReviewAllPhotosResult(action=" + this.action + ", photoId=" + this.photoId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
