package com.amazon.rabbit.android.pod.reviewphotoofdelivery;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryCommand;", "", "<init>", "()V", "Retake", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryCommand$Retake;", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewPhotoOfDeliveryCommand {

    /* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryCommand$Retake;", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryCommand;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Retake extends ReviewPhotoOfDeliveryCommand {
        public static final Retake INSTANCE = new Retake();

        private Retake() {
            super(null);
        }
    }

    private ReviewPhotoOfDeliveryCommand() {
    }

    public /* synthetic */ ReviewPhotoOfDeliveryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
