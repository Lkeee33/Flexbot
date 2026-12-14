package com.withpersona.sdk2.inquiry.shared;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextChangeListener.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TextChangeListenerKt {
    public static final void setTextChangedListener(TextView textView, TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        Object tag = textView.getTag(R$id.text_changed_listener);
        if (tag != null) {
            textView.removeTextChangedListener((TextWatcher) tag);
        }
        textView.addTextChangedListener(watcher);
        textView.setTag(R$id.text_changed_listener, watcher);
    }

    public static final void setTextChangedListener(TextView textView, final Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object tag = textView.getTag(R$id.text_changed_listener);
        if (tag != null) {
            textView.removeTextChangedListener((TextWatcher) tag);
        }
        TextWatcher textWatcher = new TextWatcher() { // from class: com.withpersona.sdk2.inquiry.shared.TextChangeListenerKt$setTextChangedListener$newListener$1
            public String oldText;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strValueOf = String.valueOf(editable);
                String str = this.oldText;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oldText");
                    str = null;
                }
                if (Intrinsics.areEqual(strValueOf, str)) {
                    return;
                }
                listener.invoke(String.valueOf(editable));
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                this.oldText = String.valueOf(charSequence);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        textView.setTag(R$id.text_changed_listener, textWatcher);
    }
}
