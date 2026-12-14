package com.amazon.rabbit.android.communication.iris.media.attachmedia;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AttachMediaInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaEvent;", "", "<init>", "()V", "TakePhoto", "SelectPhoto", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaEvent$SelectPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaEvent$TakePhoto;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AttachMediaEvent {

    /* JADX INFO: compiled from: AttachMediaInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaEvent$SelectPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaEvent;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SelectPhoto extends AttachMediaEvent {
        public static final SelectPhoto INSTANCE = new SelectPhoto();

        private SelectPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AttachMediaInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaEvent$TakePhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaEvent;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TakePhoto extends AttachMediaEvent {
        public static final TakePhoto INSTANCE = new TakePhoto();

        private TakePhoto() {
            super(null);
        }
    }

    private AttachMediaEvent() {
    }

    public /* synthetic */ AttachMediaEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
