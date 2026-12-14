package com.amazon.rabbit.android.compliance.medcard.capture;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardViewState;", "", "<init>", "()V", "TakingPhoto", "ReviewingPhoto", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardViewState$ReviewingPhoto;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardViewState$TakingPhoto;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CaptureMedCardViewState {

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardViewState$ReviewingPhoto;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardViewState;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReviewingPhoto extends CaptureMedCardViewState {
        public static final ReviewingPhoto INSTANCE = new ReviewingPhoto();

        private ReviewingPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardViewState$TakingPhoto;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardViewState;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TakingPhoto extends CaptureMedCardViewState {
        public static final TakingPhoto INSTANCE = new TakingPhoto();

        private TakingPhoto() {
            super(null);
        }
    }

    private CaptureMedCardViewState() {
    }

    public /* synthetic */ CaptureMedCardViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
