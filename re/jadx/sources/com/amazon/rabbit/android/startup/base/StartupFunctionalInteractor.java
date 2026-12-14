package com.amazon.rabbit.android.startup.base;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.startup.base.StartupFunctionalRouter;
import com.amazon.rabbit.brics.Interactor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartupFunctionalInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\b'\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH&R\u001c\u0010\u0006\u001a\u00028\u0000X\u0086.¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/startup/base/StartupFunctionalInteractor;", "R", "Lcom/amazon/rabbit/android/startup/base/StartupFunctionalRouter;", "Lcom/amazon/rabbit/brics/Interactor;", "<init>", "()V", "listener", "getListener", "()Lcom/amazon/rabbit/android/startup/base/StartupFunctionalRouter;", "setListener", "(Lcom/amazon/rabbit/android/startup/base/StartupFunctionalRouter;)V", "Lcom/amazon/rabbit/android/startup/base/StartupFunctionalRouter;", "onBindComplete", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StartupFunctionalInteractor<R extends StartupFunctionalRouter<?>> extends Interactor {
    public static final int $stable = 8;
    public R listener;

    public final R getListener() {
        R r2 = this.listener;
        if (r2 != null) {
            return r2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    public abstract void onBindComplete();

    public final void setListener(R r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.listener = r2;
    }
}
