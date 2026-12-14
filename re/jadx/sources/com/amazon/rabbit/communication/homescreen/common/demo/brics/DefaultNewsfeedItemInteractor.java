package com.amazon.rabbit.communication.homescreen.common.demo.brics;

import com.amazon.rabbit.brics.Interactor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultNewsfeedItemInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/demo/brics/DefaultNewsfeedItemInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "<init>", "()V", "demoNewsfeedItemView", "Lcom/amazon/rabbit/communication/homescreen/common/demo/brics/DefaultNewsfeedItemView;", "getDemoNewsfeedItemView", "()Lcom/amazon/rabbit/communication/homescreen/common/demo/brics/DefaultNewsfeedItemView;", "setDemoNewsfeedItemView", "(Lcom/amazon/rabbit/communication/homescreen/common/demo/brics/DefaultNewsfeedItemView;)V", "setupView", "", "view", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultNewsfeedItemInteractor extends Interactor {
    private DefaultNewsfeedItemView demoNewsfeedItemView;

    public final DefaultNewsfeedItemView getDemoNewsfeedItemView() {
        return this.demoNewsfeedItemView;
    }

    public final void setDemoNewsfeedItemView(DefaultNewsfeedItemView defaultNewsfeedItemView) {
        this.demoNewsfeedItemView = defaultNewsfeedItemView;
    }

    public final void setupView(DefaultNewsfeedItemView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.demoNewsfeedItemView = view;
    }
}
