package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class RectEvaluator implements TypeEvaluator<Rect> {
    public final Rect rect;

    public RectEvaluator(@NonNull Rect rect) {
        this.rect = rect;
    }

    @Override // android.animation.TypeEvaluator
    public final Rect evaluate(float f2, @NonNull Rect rect, @NonNull Rect rect2) {
        Rect rect3 = rect;
        Rect rect4 = rect2;
        int i2 = rect3.left;
        int i3 = i2 + ((int) ((rect4.left - i2) * f2));
        int i4 = rect3.top;
        int i5 = i4 + ((int) ((rect4.top - i4) * f2));
        int i6 = rect3.right;
        int i7 = i6 + ((int) ((rect4.right - i6) * f2));
        int i8 = rect3.bottom;
        int i9 = i8 + ((int) ((rect4.bottom - i8) * f2));
        Rect rect5 = this.rect;
        rect5.set(i3, i5, i7, i9);
        return rect5;
    }
}
