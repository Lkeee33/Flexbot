package com.amazon.rabbit.android.reusablephotocomponent.capturephoto.confirmphoto;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent;", "", "<init>", "()V", "FetchPhoto", "RetakePhoto", "ConfirmPhoto", "PhotoReviewCanceled", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$ConfirmPhoto;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$FetchPhoto;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$PhotoReviewCanceled;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$RetakePhoto;", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConfirmPhotoOnDeliveryEvent {

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$ConfirmPhoto;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent;", "<init>", "()V", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmPhoto extends ConfirmPhotoOnDeliveryEvent {
        public static final ConfirmPhoto INSTANCE = new ConfirmPhoto();

        private ConfirmPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$FetchPhoto;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent;", "<init>", "()V", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FetchPhoto extends ConfirmPhotoOnDeliveryEvent {
        public static final FetchPhoto INSTANCE = new FetchPhoto();

        private FetchPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$PhotoReviewCanceled;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent;", "<init>", "()V", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PhotoReviewCanceled extends ConfirmPhotoOnDeliveryEvent {
        public static final PhotoReviewCanceled INSTANCE = new PhotoReviewCanceled();

        private PhotoReviewCanceled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent$RetakePhoto;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryEvent;", "<init>", "()V", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhoto extends ConfirmPhotoOnDeliveryEvent {
        public static final RetakePhoto INSTANCE = new RetakePhoto();

        private RetakePhoto() {
            super(null);
        }
    }

    private ConfirmPhotoOnDeliveryEvent() {
    }

    public /* synthetic */ ConfirmPhotoOnDeliveryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
