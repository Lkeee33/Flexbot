package com.amazon.rabbit.android.business.businesshours.photoreview;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BusinessHoursPhotoReviewInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent;", "", "<init>", "()V", "ScreenLaunched", "RetakeButtonClicked", "UsePhotoButtonClicked", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent$RetakeButtonClicked;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent$UsePhotoButtonClicked;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BusinessHoursPhotoReviewEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: BusinessHoursPhotoReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent$RetakeButtonClicked;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakeButtonClicked extends BusinessHoursPhotoReviewEvent {
        public static final int $stable = 0;
        public static final RetakeButtonClicked INSTANCE = new RetakeButtonClicked();

        private RetakeButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends BusinessHoursPhotoReviewEvent {
        public static final int $stable = 0;
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent$UsePhotoButtonClicked;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UsePhotoButtonClicked extends BusinessHoursPhotoReviewEvent {
        public static final int $stable = 0;
        public static final UsePhotoButtonClicked INSTANCE = new UsePhotoButtonClicked();

        private UsePhotoButtonClicked() {
            super(null);
        }
    }

    private BusinessHoursPhotoReviewEvent() {
    }

    public /* synthetic */ BusinessHoursPhotoReviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
