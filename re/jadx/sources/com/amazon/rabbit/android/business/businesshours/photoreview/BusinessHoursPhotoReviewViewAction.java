package com.amazon.rabbit.android.business.businesshours.photoreview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.metrics.RabbitEventMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BusinessHoursPhotoReviewInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewAction;", "", "<init>", "()V", "RetakePhoto", RabbitEventMetrics.TAKE_PHOTO_CLOSED_REASON_USE_PHOTO, "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewAction$RetakePhoto;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewAction$UsePhoto;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BusinessHoursPhotoReviewViewAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: BusinessHoursPhotoReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewAction$RetakePhoto;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewAction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhoto extends BusinessHoursPhotoReviewViewAction {
        public static final int $stable = 0;
        public static final RetakePhoto INSTANCE = new RetakePhoto();

        private RetakePhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewAction$UsePhoto;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewAction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UsePhoto extends BusinessHoursPhotoReviewViewAction {
        public static final int $stable = 0;
        public static final UsePhoto INSTANCE = new UsePhoto();

        private UsePhoto() {
            super(null);
        }
    }

    private BusinessHoursPhotoReviewViewAction() {
    }

    public /* synthetic */ BusinessHoursPhotoReviewViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
