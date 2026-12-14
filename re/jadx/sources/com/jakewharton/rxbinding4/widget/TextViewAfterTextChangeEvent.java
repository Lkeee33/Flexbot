package com.jakewharton.rxbinding4.widget;

import android.text.Editable;
import android.widget.TextView;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewAfterTextChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class TextViewAfterTextChangeEvent {
    public final Editable editable;
    public final TextView view;

    public TextViewAfterTextChangeEvent(TextView view, Editable editable) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.view = view;
        this.editable = editable;
    }

    public static TextViewAfterTextChangeEvent copy$default(TextViewAfterTextChangeEvent textViewAfterTextChangeEvent, TextView view, Editable editable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            view = textViewAfterTextChangeEvent.view;
        }
        if ((i2 & 2) != 0) {
            editable = textViewAfterTextChangeEvent.editable;
        }
        textViewAfterTextChangeEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        return new TextViewAfterTextChangeEvent(view, editable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextViewAfterTextChangeEvent)) {
            return false;
        }
        TextViewAfterTextChangeEvent textViewAfterTextChangeEvent = (TextViewAfterTextChangeEvent) obj;
        return Intrinsics.areEqual(this.view, textViewAfterTextChangeEvent.view) && Intrinsics.areEqual(this.editable, textViewAfterTextChangeEvent.editable);
    }

    public final int hashCode() {
        TextView textView = this.view;
        int iHashCode = (textView != null ? textView.hashCode() : 0) * 31;
        Editable editable = this.editable;
        return iHashCode + (editable != null ? editable.hashCode() : 0);
    }

    public final String toString() {
        return "TextViewAfterTextChangeEvent(view=" + this.view + ", editable=" + ((Object) this.editable) + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
