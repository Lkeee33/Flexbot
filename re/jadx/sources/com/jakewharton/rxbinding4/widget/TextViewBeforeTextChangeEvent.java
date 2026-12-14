package com.jakewharton.rxbinding4.widget;

import a.F$$ExternalSyntheticOutline0;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewBeforeTextChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class TextViewBeforeTextChangeEvent {
    public final int after;
    public final int count;
    public final int start;
    public final CharSequence text;
    public final TextView view;

    public TextViewBeforeTextChangeEvent(TextView view, CharSequence text, int i2, int i3, int i4) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.view = view;
        this.text = text;
        this.start = i2;
        this.count = i3;
        this.after = i4;
    }

    public static TextViewBeforeTextChangeEvent copy$default(TextViewBeforeTextChangeEvent textViewBeforeTextChangeEvent, TextView view, CharSequence text, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            view = textViewBeforeTextChangeEvent.view;
        }
        if ((i5 & 2) != 0) {
            text = textViewBeforeTextChangeEvent.text;
        }
        if ((i5 & 4) != 0) {
            i2 = textViewBeforeTextChangeEvent.start;
        }
        if ((i5 & 8) != 0) {
            i3 = textViewBeforeTextChangeEvent.count;
        }
        if ((i5 & 16) != 0) {
            i4 = textViewBeforeTextChangeEvent.after;
        }
        int i6 = i4;
        textViewBeforeTextChangeEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(text, "text");
        int i7 = i2;
        return new TextViewBeforeTextChangeEvent(view, text, i7, i3, i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextViewBeforeTextChangeEvent)) {
            return false;
        }
        TextViewBeforeTextChangeEvent textViewBeforeTextChangeEvent = (TextViewBeforeTextChangeEvent) obj;
        return Intrinsics.areEqual(this.view, textViewBeforeTextChangeEvent.view) && Intrinsics.areEqual(this.text, textViewBeforeTextChangeEvent.text) && this.start == textViewBeforeTextChangeEvent.start && this.count == textViewBeforeTextChangeEvent.count && this.after == textViewBeforeTextChangeEvent.after;
    }

    public final int hashCode() {
        TextView textView = this.view;
        int iHashCode = (textView != null ? textView.hashCode() : 0) * 31;
        CharSequence charSequence = this.text;
        return Integer.hashCode(this.after) + F$$ExternalSyntheticOutline0.m(this.count, F$$ExternalSyntheticOutline0.m(this.start, (iHashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextViewBeforeTextChangeEvent(view=");
        sb.append(this.view);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", after=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.after, sb);
    }
}
