package com.jakewharton.rxbinding4.view;

import a.F$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewLayoutChangeEventObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ViewLayoutChangeEvent {
    public final int bottom;
    public final int left;
    public final int oldBottom;
    public final int oldLeft;
    public final int oldRight;
    public final int oldTop;
    public final int right;
    public final int top;
    public final View view;

    public ViewLayoutChangeEvent(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.view = view;
        this.left = i2;
        this.top = i3;
        this.right = i4;
        this.bottom = i5;
        this.oldLeft = i6;
        this.oldTop = i7;
        this.oldRight = i8;
        this.oldBottom = i9;
    }

    public static ViewLayoutChangeEvent copy$default(ViewLayoutChangeEvent viewLayoutChangeEvent, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            view = viewLayoutChangeEvent.view;
        }
        if ((i10 & 2) != 0) {
            i2 = viewLayoutChangeEvent.left;
        }
        if ((i10 & 4) != 0) {
            i3 = viewLayoutChangeEvent.top;
        }
        if ((i10 & 8) != 0) {
            i4 = viewLayoutChangeEvent.right;
        }
        if ((i10 & 16) != 0) {
            i5 = viewLayoutChangeEvent.bottom;
        }
        if ((i10 & 32) != 0) {
            i6 = viewLayoutChangeEvent.oldLeft;
        }
        if ((i10 & 64) != 0) {
            i7 = viewLayoutChangeEvent.oldTop;
        }
        if ((i10 & 128) != 0) {
            i8 = viewLayoutChangeEvent.oldRight;
        }
        if ((i10 & 256) != 0) {
            i9 = viewLayoutChangeEvent.oldBottom;
        }
        int i11 = i9;
        viewLayoutChangeEvent.getClass();
        Intrinsics.checkParameterIsNotNull(view, "view");
        int i12 = i8;
        int i13 = i6;
        int i14 = i7;
        int i15 = i5;
        int i16 = i3;
        return new ViewLayoutChangeEvent(view, i2, i16, i4, i15, i13, i14, i12, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewLayoutChangeEvent)) {
            return false;
        }
        ViewLayoutChangeEvent viewLayoutChangeEvent = (ViewLayoutChangeEvent) obj;
        return Intrinsics.areEqual(this.view, viewLayoutChangeEvent.view) && this.left == viewLayoutChangeEvent.left && this.top == viewLayoutChangeEvent.top && this.right == viewLayoutChangeEvent.right && this.bottom == viewLayoutChangeEvent.bottom && this.oldLeft == viewLayoutChangeEvent.oldLeft && this.oldTop == viewLayoutChangeEvent.oldTop && this.oldRight == viewLayoutChangeEvent.oldRight && this.oldBottom == viewLayoutChangeEvent.oldBottom;
    }

    public final int hashCode() {
        View view = this.view;
        return Integer.hashCode(this.oldBottom) + F$$ExternalSyntheticOutline0.m(this.oldRight, F$$ExternalSyntheticOutline0.m(this.oldTop, F$$ExternalSyntheticOutline0.m(this.oldLeft, F$$ExternalSyntheticOutline0.m(this.bottom, F$$ExternalSyntheticOutline0.m(this.right, F$$ExternalSyntheticOutline0.m(this.top, F$$ExternalSyntheticOutline0.m(this.left, (view != null ? view.hashCode() : 0) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewLayoutChangeEvent(view=");
        sb.append(this.view);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(", oldLeft=");
        sb.append(this.oldLeft);
        sb.append(", oldTop=");
        sb.append(this.oldTop);
        sb.append(", oldRight=");
        sb.append(this.oldRight);
        sb.append(", oldBottom=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.oldBottom, sb);
    }
}
