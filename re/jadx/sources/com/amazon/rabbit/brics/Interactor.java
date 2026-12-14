package com.amazon.rabbit.brics;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Interactor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\u0005H\u0014J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\u0017\u0010\f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0010¢\u0006\u0002\b\rJ\r\u0010\u000e\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0010¢\u0006\u0002\b\u0011J\r\u0010\u0012\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0007H\u0010¢\u0006\u0002\b\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/brics/Interactor;", "", "<init>", "()V", "onAttach", "", "savedState", "Landroid/os/Bundle;", "onSaveInstanceState", "onDetach", "onRestart", "onSuspend", "dispatchAttach", "dispatchAttach$RabbitAndroidBrics_release", "dispatchDetach", "dispatchDetach$RabbitAndroidBrics_release", "dispatchRestart", "dispatchRestart$RabbitAndroidBrics_release", "dispatchSuspend", "dispatchSuspend$RabbitAndroidBrics_release", "dispatchSaveInstanceState", "outState", "dispatchSaveInstanceState$RabbitAndroidBrics_release", "lifecycleScopeDelegate", "Lkotlin/Function0;", "Lkotlinx/coroutines/CoroutineScope;", "getLifecycleScopeDelegate$RabbitAndroidBrics_release", "()Lkotlin/jvm/functions/Function0;", "setLifecycleScopeDelegate$RabbitAndroidBrics_release", "(Lkotlin/jvm/functions/Function0;)V", "lifecycleScope", "getLifecycleScope", "()Lkotlinx/coroutines/CoroutineScope;", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class Interactor {
    public Function0<? extends CoroutineScope> lifecycleScopeDelegate;

    public void dispatchAttach$RabbitAndroidBrics_release(Bundle savedState) {
        onAttach(savedState);
    }

    public void dispatchDetach$RabbitAndroidBrics_release() {
        onDetach();
    }

    public void dispatchRestart$RabbitAndroidBrics_release(Bundle savedState) {
        onRestart(savedState);
    }

    public void dispatchSaveInstanceState$RabbitAndroidBrics_release(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        onSaveInstanceState(outState);
    }

    public void dispatchSuspend$RabbitAndroidBrics_release() {
        onSuspend();
    }

    public final CoroutineScope getLifecycleScope() {
        return getLifecycleScopeDelegate$RabbitAndroidBrics_release().invoke();
    }

    public final Function0<CoroutineScope> getLifecycleScopeDelegate$RabbitAndroidBrics_release() {
        Function0 function0 = this.lifecycleScopeDelegate;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleScopeDelegate");
        return null;
    }

    public void onAttach(Bundle savedState) {
    }

    public void onDetach() {
    }

    public void onRestart(Bundle savedState) {
    }

    public void onSaveInstanceState(Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
    }

    public void onSuspend() {
    }

    public final void setLifecycleScopeDelegate$RabbitAndroidBrics_release(Function0<? extends CoroutineScope> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.lifecycleScopeDelegate = function0;
    }
}
