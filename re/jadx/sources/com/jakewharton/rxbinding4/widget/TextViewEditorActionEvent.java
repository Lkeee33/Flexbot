package com.jakewharton.rxbinding4.widget;

import a.F$$ExternalSyntheticOutline0;
import android.view.KeyEvent;
import android.widget.TextView;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextViewEditorActionEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class TextViewEditorActionEvent {
    public final int actionId;
    public final KeyEvent keyEvent;
    public final TextView view;

    public TextViewEditorActionEvent(TextView view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.view = view;
        this.actionId = i2;
        this.keyEvent = keyEvent;
    }

    public static TextViewEditorActionEvent copy$default(TextViewEditorActionEvent textViewEditorActionEvent, TextView view, int i2, KeyEvent keyEvent, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            view = textViewEditorActionEvent.view;
        }
        if ((i3 & 2) != 0) {
            i2 = textViewEditorActionEvent.actionId;
        }
        if ((i3 & 4) != 0) {
            keyEvent = textViewEditorActionEvent.keyEvent;
        }
        textViewEditorActionEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        return new TextViewEditorActionEvent(view, i2, keyEvent);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextViewEditorActionEvent)) {
            return false;
        }
        TextViewEditorActionEvent textViewEditorActionEvent = (TextViewEditorActionEvent) obj;
        return Intrinsics.areEqual(this.view, textViewEditorActionEvent.view) && this.actionId == textViewEditorActionEvent.actionId && Intrinsics.areEqual(this.keyEvent, textViewEditorActionEvent.keyEvent);
    }

    public final int hashCode() {
        TextView textView = this.view;
        int iM = F$$ExternalSyntheticOutline0.m(this.actionId, (textView != null ? textView.hashCode() : 0) * 31, 31);
        KeyEvent keyEvent = this.keyEvent;
        return iM + (keyEvent != null ? keyEvent.hashCode() : 0);
    }

    public final String toString() {
        return "TextViewEditorActionEvent(view=" + this.view + ", actionId=" + this.actionId + ", keyEvent=" + this.keyEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
