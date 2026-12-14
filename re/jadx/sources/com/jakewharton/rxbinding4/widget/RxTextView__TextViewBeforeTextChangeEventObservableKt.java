package com.jakewharton.rxbinding4.widget;

import android.widget.TextView;
import androidx.annotation.CheckResult;
import com.jakewharton.rxbinding4.InitialValueObservable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewBeforeTextChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class RxTextView__TextViewBeforeTextChangeEventObservableKt {
    @CheckResult
    public static final InitialValueObservable<TextViewBeforeTextChangeEvent> beforeTextChangeEvents(TextView beforeTextChangeEvents) {
        Intrinsics.checkParameterIsNotNull(beforeTextChangeEvents, "$this$beforeTextChangeEvents");
        return new TextViewBeforeTextChangeEventObservable(beforeTextChangeEvents);
    }
}
