package com.jakewharton.rxbinding4.view;

import android.view.View;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAttachEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ViewAttachDetachedEvent extends ViewAttachEvent {
    public final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewAttachDetachedEvent(View view) {
        super(0);
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.view = view;
    }

    public static ViewAttachDetachedEvent copy$default(ViewAttachDetachedEvent viewAttachDetachedEvent, View view, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            view = viewAttachDetachedEvent.view;
        }
        viewAttachDetachedEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        return new ViewAttachDetachedEvent(view);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ViewAttachDetachedEvent) && Intrinsics.areEqual(this.view, ((ViewAttachDetachedEvent) obj).view);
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
        return "ViewAttachDetachedEvent(view=" + this.view + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
