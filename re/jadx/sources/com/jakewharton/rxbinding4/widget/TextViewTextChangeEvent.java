package com.jakewharton.rxbinding4.widget;

import a.F$$ExternalSyntheticOutline0;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewTextChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class TextViewTextChangeEvent {
    public final int before;
    public final int count;
    public final int start;
    public final CharSequence text;
    public final TextView view;

    public TextViewTextChangeEvent(TextView view, CharSequence text, int i2, int i3, int i4) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.view = view;
        this.text = text;
        this.start = i2;
        this.before = i3;
        this.count = i4;
    }

    public static TextViewTextChangeEvent copy$default(TextViewTextChangeEvent textViewTextChangeEvent, TextView view, CharSequence text, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            view = textViewTextChangeEvent.view;
        }
        if ((i5 & 2) != 0) {
            text = textViewTextChangeEvent.text;
        }
        if ((i5 & 4) != 0) {
            i2 = textViewTextChangeEvent.start;
        }
        if ((i5 & 8) != 0) {
            i3 = textViewTextChangeEvent.before;
        }
        if ((i5 & 16) != 0) {
            i4 = textViewTextChangeEvent.count;
        }
        int i6 = i4;
        textViewTextChangeEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(text, "text");
        int i7 = i2;
        return new TextViewTextChangeEvent(view, text, i7, i3, i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextViewTextChangeEvent)) {
            return false;
        }
        TextViewTextChangeEvent textViewTextChangeEvent = (TextViewTextChangeEvent) obj;
        return Intrinsics.areEqual(this.view, textViewTextChangeEvent.view) && Intrinsics.areEqual(this.text, textViewTextChangeEvent.text) && this.start == textViewTextChangeEvent.start && this.before == textViewTextChangeEvent.before && this.count == textViewTextChangeEvent.count;
    }

    public final int hashCode() {
        TextView textView = this.view;
        int iHashCode = (textView != null ? textView.hashCode() : 0) * 31;
        CharSequence charSequence = this.text;
        return Integer.hashCode(this.count) + F$$ExternalSyntheticOutline0.m(this.before, F$$ExternalSyntheticOutline0.m(this.start, (iHashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextViewTextChangeEvent(view=");
        sb.append(this.view);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", before=");
        sb.append(this.before);
        sb.append(", count=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.count, sb);
    }
}
