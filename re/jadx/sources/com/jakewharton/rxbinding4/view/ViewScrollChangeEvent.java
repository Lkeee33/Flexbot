package com.jakewharton.rxbinding4.view;

import a.F$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewLayoutChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ViewScrollChangeEvent {
    public final int oldScrollX;
    public final int oldScrollY;
    public final int scrollX;
    public final int scrollY;
    public final View view;

    public ViewScrollChangeEvent(View view, int i2, int i3, int i4, int i5) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.view = view;
        this.scrollX = i2;
        this.scrollY = i3;
        this.oldScrollX = i4;
        this.oldScrollY = i5;
    }

    public static ViewScrollChangeEvent copy$default(ViewScrollChangeEvent viewScrollChangeEvent, View view, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            view = viewScrollChangeEvent.view;
        }
        if ((i6 & 2) != 0) {
            i2 = viewScrollChangeEvent.scrollX;
        }
        if ((i6 & 4) != 0) {
            i3 = viewScrollChangeEvent.scrollY;
        }
        if ((i6 & 8) != 0) {
            i4 = viewScrollChangeEvent.oldScrollX;
        }
        if ((i6 & 16) != 0) {
            i5 = viewScrollChangeEvent.oldScrollY;
        }
        int i7 = i5;
        viewScrollChangeEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        int i8 = i3;
        return new ViewScrollChangeEvent(view, i2, i8, i4, i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewScrollChangeEvent)) {
            return false;
        }
        ViewScrollChangeEvent viewScrollChangeEvent = (ViewScrollChangeEvent) obj;
        return Intrinsics.areEqual(this.view, viewScrollChangeEvent.view) && this.scrollX == viewScrollChangeEvent.scrollX && this.scrollY == viewScrollChangeEvent.scrollY && this.oldScrollX == viewScrollChangeEvent.oldScrollX && this.oldScrollY == viewScrollChangeEvent.oldScrollY;
    }

    public final int hashCode() {
        View view = this.view;
        return Integer.hashCode(this.oldScrollY) + F$$ExternalSyntheticOutline0.m(this.oldScrollX, F$$ExternalSyntheticOutline0.m(this.scrollY, F$$ExternalSyntheticOutline0.m(this.scrollX, (view != null ? view.hashCode() : 0) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewScrollChangeEvent(view=");
        sb.append(this.view);
        sb.append(", scrollX=");
        sb.append(this.scrollX);
        sb.append(", scrollY=");
        sb.append(this.scrollY);
        sb.append(", oldScrollX=");
        sb.append(this.oldScrollX);
        sb.append(", oldScrollY=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.oldScrollY, sb);
    }
}
