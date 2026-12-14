package com.amazon.rabbit.android.compliance.medcard.review;

import com.amazon.rabbit.android.dvic.common.metrics.RabbitEventMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MedCardPhotoReviewInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewAction;", "", "<init>", "()V", "RetakePhoto", RabbitEventMetrics.TAKE_PHOTO_CLOSED_REASON_USE_PHOTO, "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewAction$RetakePhoto;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewAction$UsePhoto;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MedCardPhotoReviewViewAction {

    /* JADX INFO: compiled from: MedCardPhotoReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewAction$RetakePhoto;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewAction;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhoto extends MedCardPhotoReviewViewAction {
        public static final RetakePhoto INSTANCE = new RetakePhoto();

        private RetakePhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MedCardPhotoReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewAction$UsePhoto;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewAction;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UsePhoto extends MedCardPhotoReviewViewAction {
        public static final UsePhoto INSTANCE = new UsePhoto();

        private UsePhoto() {
            super(null);
        }
    }

    private MedCardPhotoReviewViewAction() {
    }

    public /* synthetic */ MedCardPhotoReviewViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
