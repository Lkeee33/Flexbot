package com.jakewharton.rxbinding4.widget;

import android.widget.TextView;
import androidx.annotation.CheckResult;
import com.jakewharton.rxbinding4.InitialValueObservable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewTextChangesObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class RxTextView__TextViewTextChangesObservableKt {
    @CheckResult
    public static final InitialValueObservable<CharSequence> textChanges(TextView textChanges) {
        Intrinsics.checkParameterIsNotNull(textChanges, "$this$textChanges");
        return new TextViewTextChangesObservable(textChanges);
    }
}
