package com.amazon.rabbit.android.communication.iris.media.attachmedia;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AttachMediaInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaCommand;", "", "<init>", "()V", "LaunchTakePhoto", "LaunchSelectPhoto", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaCommand$LaunchSelectPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaCommand$LaunchTakePhoto;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AttachMediaCommand {

    /* JADX INFO: compiled from: AttachMediaInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaCommand$LaunchSelectPhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaCommand;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchSelectPhoto extends AttachMediaCommand {
        public static final LaunchSelectPhoto INSTANCE = new LaunchSelectPhoto();

        private LaunchSelectPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AttachMediaInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaCommand$LaunchTakePhoto;", "Lcom/amazon/rabbit/android/communication/iris/media/attachmedia/AttachMediaCommand;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchTakePhoto extends AttachMediaCommand {
        public static final LaunchTakePhoto INSTANCE = new LaunchTakePhoto();

        private LaunchTakePhoto() {
            super(null);
        }
    }

    private AttachMediaCommand() {
    }

    public /* synthetic */ AttachMediaCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
