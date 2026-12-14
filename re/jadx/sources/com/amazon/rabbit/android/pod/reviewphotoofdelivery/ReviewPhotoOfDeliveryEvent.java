package com.amazon.rabbit.android.pod.reviewphotoofdelivery;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryEvent;", "", "<init>", "()V", "FetchPhoto", "RetakePhoto", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryEvent$FetchPhoto;", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryEvent$RetakePhoto;", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewPhotoOfDeliveryEvent {

    /* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryEvent$FetchPhoto;", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryEvent;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FetchPhoto extends ReviewPhotoOfDeliveryEvent {
        public static final FetchPhoto INSTANCE = new FetchPhoto();

        private FetchPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryEvent$RetakePhoto;", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryEvent;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhoto extends ReviewPhotoOfDeliveryEvent {
        public static final RetakePhoto INSTANCE = new RetakePhoto();

        private RetakePhoto() {
            super(null);
        }
    }

    private ReviewPhotoOfDeliveryEvent() {
    }

    public /* synthetic */ ReviewPhotoOfDeliveryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
