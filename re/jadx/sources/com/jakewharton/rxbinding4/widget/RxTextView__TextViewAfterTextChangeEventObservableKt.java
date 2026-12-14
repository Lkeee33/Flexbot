package com.jakewharton.rxbinding4.widget;

import android.widget.TextView;
import androidx.annotation.CheckResult;
import com.jakewharton.rxbinding4.InitialValueObservable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewAfterTextChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class RxTextView__TextViewAfterTextChangeEventObservableKt {
    @CheckResult
    public static final InitialValueObservable<TextViewAfterTextChangeEvent> afterTextChangeEvents(TextView afterTextChangeEvents) {
        Intrinsics.checkParameterIsNotNull(afterTextChangeEvents, "$this$afterTextChangeEvents");
        return new TextViewAfterTextChangeEventObservable(afterTextChangeEvents);
    }
}
