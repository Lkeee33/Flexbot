package com.amazon.rabbit.communication.homescreen.common.demo.brics;

import android.content.Context;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.communication.homescreen.common.viewitems.NewsfeedItemViewImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultNewsfeedItemView.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/demo/brics/DefaultNewsfeedItemView;", "Lcom/amazon/rabbit/communication/homescreen/common/viewitems/NewsfeedItemViewImpl;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultNewsfeedItemView extends NewsfeedItemViewImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultNewsfeedItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        DaggerAndroid.inject(this);
    }
}
