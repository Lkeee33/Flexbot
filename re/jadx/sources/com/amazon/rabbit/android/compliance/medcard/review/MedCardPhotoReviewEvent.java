package com.amazon.rabbit.android.compliance.medcard.review;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MedCardPhotoReviewInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent;", "", "<init>", "()V", "Init", "RetakeButtonClicked", "UseButtonClicked", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent$Init;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent$RetakeButtonClicked;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent$UseButtonClicked;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MedCardPhotoReviewEvent {

    /* JADX INFO: compiled from: MedCardPhotoReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent$Init;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends MedCardPhotoReviewEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MedCardPhotoReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent$RetakeButtonClicked;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakeButtonClicked extends MedCardPhotoReviewEvent {
        public static final RetakeButtonClicked INSTANCE = new RetakeButtonClicked();

        private RetakeButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MedCardPhotoReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent$UseButtonClicked;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UseButtonClicked extends MedCardPhotoReviewEvent {
        public static final UseButtonClicked INSTANCE = new UseButtonClicked();

        private UseButtonClicked() {
            super(null);
        }
    }

    private MedCardPhotoReviewEvent() {
    }

    public /* synthetic */ MedCardPhotoReviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
