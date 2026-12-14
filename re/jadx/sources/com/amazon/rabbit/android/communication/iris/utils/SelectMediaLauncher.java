package com.amazon.rabbit.android.communication.iris.utils;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectMediaLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/utils/SelectMediaLauncher;", "", "launchGallery", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "listener", "Lcom/amazon/rabbit/android/communication/iris/utils/SelectMediaListener;", "getListener", "()Lcom/amazon/rabbit/android/communication/iris/utils/SelectMediaListener;", "setListener", "(Lcom/amazon/rabbit/android/communication/iris/utils/SelectMediaListener;)V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SelectMediaLauncher {
    SelectMediaListener getListener();

    void launchGallery(AppCompatActivity activity);

    void setListener(SelectMediaListener selectMediaListener);
}
