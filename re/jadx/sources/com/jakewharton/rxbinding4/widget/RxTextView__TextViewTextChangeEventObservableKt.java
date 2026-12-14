package com.jakewharton.rxbinding4.widget;

import android.widget.TextView;
import androidx.annotation.CheckResult;
import com.jakewharton.rxbinding4.InitialValueObservable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewTextChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class RxTextView__TextViewTextChangeEventObservableKt {
    @CheckResult
    public static final InitialValueObservable<TextViewTextChangeEvent> textChangeEvents(TextView textChangeEvents) {
        Intrinsics.checkParameterIsNotNull(textChangeEvents, "$this$textChangeEvents");
        return new TextViewTextChangeEventObservable(textChangeEvents);
    }
}
