package com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent;", "", "<init>", "()V", "FetchPhotos", "CapturedPhotoClicked", "ContinueButtonClicked", "RetakePhotoButtonClicked", "BackPressed", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$BackPressed;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$CapturedPhotoClicked;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$ContinueButtonClicked;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$FetchPhotos;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$RetakePhotoButtonClicked;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewAllPhotosEvent {

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$BackPressed;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BackPressed extends ReviewAllPhotosEvent {
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BackPressed);
        }

        public int hashCode() {
            return 1711991391;
        }

        public String toString() {
            return "BackPressed";
        }
    }

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$CapturedPhotoClicked;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent;", "photoId", "", "<init>", "(Ljava/lang/String;)V", "getPhotoId$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CapturedPhotoClicked extends ReviewAllPhotosEvent {
        private final String photoId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CapturedPhotoClicked(String photoId) {
            super(null);
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            this.photoId = photoId;
        }

        public static /* synthetic */ CapturedPhotoClicked copy$default(CapturedPhotoClicked capturedPhotoClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = capturedPhotoClicked.photoId;
            }
            return capturedPhotoClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
        public final String getPhotoId() {
            return this.photoId;
        }

        public final CapturedPhotoClicked copy(String photoId) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            return new CapturedPhotoClicked(photoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CapturedPhotoClicked) && Intrinsics.areEqual(this.photoId, ((CapturedPhotoClicked) other).photoId);
        }

        public final String getPhotoId$RabbitAndroidQuestionVerification_release() {
            return this.photoId;
        }

        public int hashCode() {
            return this.photoId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CapturedPhotoClicked(photoId=", this.photoId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$ContinueButtonClicked;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContinueButtonClicked extends ReviewAllPhotosEvent {
        public static final ContinueButtonClicked INSTANCE = new ContinueButtonClicked();

        private ContinueButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ContinueButtonClicked);
        }

        public int hashCode() {
            return -1725923502;
        }

        public String toString() {
            return "ContinueButtonClicked";
        }
    }

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$FetchPhotos;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FetchPhotos extends ReviewAllPhotosEvent {
        public static final FetchPhotos INSTANCE = new FetchPhotos();

        private FetchPhotos() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FetchPhotos);
        }

        public int hashCode() {
            return -536955649;
        }

        public String toString() {
            return "FetchPhotos";
        }
    }

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent$RetakePhotoButtonClicked;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosEvent;", "photoId", "", "<init>", "(Ljava/lang/String;)V", "getPhotoId$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RetakePhotoButtonClicked extends ReviewAllPhotosEvent {
        private final String photoId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RetakePhotoButtonClicked(String photoId) {
            super(null);
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            this.photoId = photoId;
        }

        public static /* synthetic */ RetakePhotoButtonClicked copy$default(RetakePhotoButtonClicked retakePhotoButtonClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = retakePhotoButtonClicked.photoId;
            }
            return retakePhotoButtonClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
        public final String getPhotoId() {
            return this.photoId;
        }

        public final RetakePhotoButtonClicked copy(String photoId) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            return new RetakePhotoButtonClicked(photoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RetakePhotoButtonClicked) && Intrinsics.areEqual(this.photoId, ((RetakePhotoButtonClicked) other).photoId);
        }

        public final String getPhotoId$RabbitAndroidQuestionVerification_release() {
            return this.photoId;
        }

        public int hashCode() {
            return this.photoId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RetakePhotoButtonClicked(photoId=", this.photoId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ReviewAllPhotosEvent() {
    }

    public /* synthetic */ ReviewAllPhotosEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
