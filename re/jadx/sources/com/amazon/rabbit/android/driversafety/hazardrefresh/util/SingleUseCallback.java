package com.amazon.rabbit.android.driversafety.hazardrefresh.util;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleUseCallback.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0004R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardrefresh/util/SingleUseCallback;", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "", "", "onInvoke", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "wasInvoked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invoke", "success", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SingleUseCallback {
    private final Function1<Boolean, Unit> callback;
    private final Function0<Unit> onInvoke;
    private final AtomicBoolean wasInvoked;

    /* JADX WARN: Multi-variable type inference failed */
    public SingleUseCallback(Function1<? super Boolean, Unit> callback, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.onInvoke = function0;
        this.wasInvoked = new AtomicBoolean(false);
    }

    public /* synthetic */ SingleUseCallback(Function1 function1, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i2 & 2) != 0 ? null : function0);
    }

    public static /* synthetic */ void invoke$default(SingleUseCallback singleUseCallback, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        singleUseCallback.invoke(z2);
    }

    public final void invoke(boolean success) {
        if (this.wasInvoked.compareAndSet(false, true)) {
            this.callback.invoke(Boolean.valueOf(success));
            Function0<Unit> function0 = this.onInvoke;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
