package com.amazon.rabbit.android.communication.iris.media.confirmmedia;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoViewState;", "", "<init>", "()V", "Idle", "Review", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoViewState$Idle;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoViewState$Review;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConfirmPhotoViewState {

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoViewState$Idle;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoViewState;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ConfirmPhotoViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoViewState$Review;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoViewState;", "filePath", "", "photoId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFilePath$RabbitFeedback_Android_release", "()Ljava/lang/String;", "getPhotoId$RabbitFeedback_Android_release", "component1", "component1$RabbitFeedback_Android_release", "component2", "component2$RabbitFeedback_Android_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Review extends ConfirmPhotoViewState {
        private final String filePath;
        private final String photoId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Review(String filePath, String photoId) {
            super(null);
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            this.filePath = filePath;
            this.photoId = photoId;
        }

        public static /* synthetic */ Review copy$default(Review review, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = review.filePath;
            }
            if ((i2 & 2) != 0) {
                str2 = review.photoId;
            }
            return review.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitFeedback_Android_release, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        /* JADX INFO: renamed from: component2$RabbitFeedback_Android_release, reason: from getter */
        public final String getPhotoId() {
            return this.photoId;
        }

        public final Review copy(String filePath, String photoId) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            return new Review(filePath, photoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return Intrinsics.areEqual(this.filePath, review.filePath) && Intrinsics.areEqual(this.photoId, review.photoId);
        }

        public final String getFilePath$RabbitFeedback_Android_release() {
            return this.filePath;
        }

        public final String getPhotoId$RabbitFeedback_Android_release() {
            return this.photoId;
        }

        public int hashCode() {
            return this.photoId.hashCode() + (this.filePath.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Review(filePath=", this.filePath, ", photoId=", this.photoId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ConfirmPhotoViewState() {
    }

    public /* synthetic */ ConfirmPhotoViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
