package com.amazon.rabbit.android.gallery.singleimage;

import com.amazon.rabbit.brics.ViewRouter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleImageRouter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageRouter;", "Lcom/amazon/rabbit/brics/ViewRouter;", "Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageContract;", "Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageInteractor;", "interactor", "builder", "Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageBuilder;", "closeListener", "Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageRouter$CloseListener;", "<init>", "(Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageInteractor;Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageBuilder;Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageRouter$CloseListener;)V", "close", "", "onBackPressed", "default", "Lkotlin/Function0;", "CloseListener", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SingleImageRouter extends ViewRouter<SingleImageContract, SingleImageInteractor> {
    private final CloseListener closeListener;

    /* JADX INFO: compiled from: SingleImageRouter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/gallery/singleimage/SingleImageRouter$CloseListener;", "", "close", "", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface CloseListener {
        void close();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleImageRouter(SingleImageInteractor interactor, SingleImageBuilder builder, CloseListener closeListener) {
        super(interactor, builder);
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.closeListener = closeListener;
    }

    public final void close() {
        this.closeListener.close();
    }

    @Override // com.amazon.rabbit.brics.Router
    public void onBackPressed(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "default");
        this.closeListener.close();
    }
}
