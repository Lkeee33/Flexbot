package com.jakewharton.rxbinding4.view;

import android.view.View;
import androidx.annotation.CheckResult;
import io.reactivex.rxjava3.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewVisibilityConsumer.kt */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class RxView__ViewVisibilityConsumerKt {
    @CheckResult
    public static final Consumer<? super Boolean> visibility(View view) {
        return visibility$default(view, 0, 1, null);
    }

    @CheckResult
    public static final Consumer<? super Boolean> visibility(final View visibility, final int i2) {
        Intrinsics.checkParameterIsNotNull(visibility, "$this$visibility");
        if (i2 == 0) {
            throw new IllegalArgumentException("Setting visibility to VISIBLE when false would have no effect.");
        }
        if (i2 == 4 || i2 == 8) {
            return new Consumer<Boolean>() { // from class: com.jakewharton.rxbinding4.view.RxView__ViewVisibilityConsumerKt.visibility.3
                @Override // io.reactivex.rxjava3.functions.Consumer
                public final void accept(Boolean bool) {
                    Boolean value = bool;
                    Intrinsics.checkExpressionValueIsNotNull(value, "value");
                    visibility.setVisibility(value.booleanValue() ? 0 : i2);
                }
            };
        }
        throw new IllegalArgumentException("Must set visibility to INVISIBLE or GONE when false.");
    }

    public static /* synthetic */ Consumer visibility$default(View view, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 8;
        }
        return RxView.visibility(view, i2);
    }
}
