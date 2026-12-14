package com.amazon.rabbit.android.communication.iris.media.confirmmedia;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent;", "", "<init>", "()V", "FetchPhoto", "RetakePhoto", "ConfirmPhoto", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent$ConfirmPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent$FetchPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent$RetakePhoto;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConfirmPhotoEvent {

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent$ConfirmPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmPhoto extends ConfirmPhotoEvent {
        public static final ConfirmPhoto INSTANCE = new ConfirmPhoto();

        private ConfirmPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent$FetchPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FetchPhoto extends ConfirmPhotoEvent {
        public static final FetchPhoto INSTANCE = new FetchPhoto();

        private FetchPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent$RetakePhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoEvent;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhoto extends ConfirmPhotoEvent {
        public static final RetakePhoto INSTANCE = new RetakePhoto();

        private RetakePhoto() {
            super(null);
        }
    }

    private ConfirmPhotoEvent() {
    }

    public /* synthetic */ ConfirmPhotoEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
