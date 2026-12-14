package com.jakewharton.rxbinding4.view;

import android.view.View;
import androidx.annotation.CheckResult;
import com.jakewharton.rxbinding4.InitialValueObservable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewFocusChangeObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class RxView__ViewFocusChangeObservableKt {
    @CheckResult
    public static final InitialValueObservable<Boolean> focusChanges(View focusChanges) {
        Intrinsics.checkParameterIsNotNull(focusChanges, "$this$focusChanges");
        return new ViewFocusChangeObservable(focusChanges);
    }
}
