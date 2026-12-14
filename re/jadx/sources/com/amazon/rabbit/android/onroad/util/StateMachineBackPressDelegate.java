package com.amazon.rabbit.android.onroad.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: StateMachineBackPressDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/util/StateMachineBackPressDelegate;", "", "stateMachineBackPressHandler", "Lkotlin/Function0;", "", "getStateMachineBackPressHandler", "()Lkotlin/jvm/functions/Function0;", "setStateMachineBackPressHandler", "(Lkotlin/jvm/functions/Function0;)V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineBackPressDelegate {
    Function0<Unit> getStateMachineBackPressHandler();

    void setStateMachineBackPressHandler(Function0<Unit> function0);
}
