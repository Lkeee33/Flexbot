package com.amazon.rabbit.android.communication.iris.utils;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: CaptureMediaLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&R\u0018\u0010\r\u001a\u00020\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaLauncher;", "", "launchPhotoCapture", "", "context", "Landroid/content/Context;", "shouldCapture", "", "mediaReferenceId", "", "finishLaunching", "output", "Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaTaskResult;", "listener", "Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaListener;", "getListener", "()Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaListener;", "setListener", "(Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaListener;)V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CaptureMediaLauncher {
    void finishLaunching(CaptureMediaTaskResult output);

    CaptureMediaListener getListener();

    void launchPhotoCapture(Context context, boolean shouldCapture, String mediaReferenceId);

    void setListener(CaptureMediaListener captureMediaListener);
}
