package com.amazon.rabbit.android.gallery.singleimage;

import com.amazon.rabbit.brics.Interactor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleImageInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "<init>", "()V", "router", "Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageRouter;", "getRouter$RabbitAndroidGallery_release", "()Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageRouter;", "setRouter$RabbitAndroidGallery_release", "(Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageRouter;)V", "close", "", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SingleImageInteractor extends Interactor {
    public SingleImageRouter router;

    public final void close() {
        getRouter$RabbitAndroidGallery_release().close();
    }

    public final SingleImageRouter getRouter$RabbitAndroidGallery_release() {
        SingleImageRouter singleImageRouter = this.router;
        if (singleImageRouter != null) {
            return singleImageRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("router");
        return null;
    }

    public final void setRouter$RabbitAndroidGallery_release(SingleImageRouter singleImageRouter) {
        Intrinsics.checkNotNullParameter(singleImageRouter, "<set-?>");
        this.router = singleImageRouter;
    }
}
