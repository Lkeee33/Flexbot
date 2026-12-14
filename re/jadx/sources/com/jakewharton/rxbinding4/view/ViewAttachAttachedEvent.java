package com.jakewharton.rxbinding4.view;

import android.view.View;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAttachEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ViewAttachAttachedEvent extends ViewAttachEvent {
    public final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewAttachAttachedEvent(View view) {
        super(0);
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.view = view;
    }

    public static ViewAttachAttachedEvent copy$default(ViewAttachAttachedEvent viewAttachAttachedEvent, View view, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            view = viewAttachAttachedEvent.view;
        }
        viewAttachAttachedEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        return new ViewAttachAttachedEvent(view);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ViewAttachAttachedEvent) && Intrinsics.areEqual(this.view, ((ViewAttachAttachedEvent) obj).view);
        }
        return true;
    }

    public final int hashCode() {
        View view = this.view;
        if (view != null) {
            return view.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "ViewAttachAttachedEvent(view=" + this.view + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
