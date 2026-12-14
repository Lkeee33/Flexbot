package com.scandit.datacapture.core.internal.module.ui.icon;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.scandit.datacapture.core.ui.icon.ScanditIcon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends LayerDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6907a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Drawable[] drawables) {
        super(drawables);
        Intrinsics.checkNotNullParameter(drawables, "drawables");
        this.f6907a = 0.5f;
        setLayerGravity(1, 17);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        ScanditIcon.Companion.getClass();
        return ((Number) ScanditIcon.f7536i.getValue()).intValue();
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        ScanditIcon.Companion.getClass();
        return ((Number) ScanditIcon.f7536i.getValue()).intValue();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i2, int i3, int i4, int i5) {
        int iMin = Math.min(i4 - i2, i5 - i3);
        setLayerSize(0, iMin, iMin);
        Drawable drawable = getDrawable(1);
        if (drawable == null) {
            super.setBounds(i2, i3, i4, i5);
            return;
        }
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        boolean z2 = intrinsicHeight >= intrinsicWidth;
        float f2 = iMin * this.f6907a;
        float f3 = f2 / (z2 ? intrinsicHeight / intrinsicWidth : intrinsicWidth / intrinsicHeight);
        int i6 = (int) (z2 ? f3 : f2);
        if (!z2) {
            f2 = f3;
        }
        setLayerSize(1, i6, (int) f2);
        super.setBounds(i2, i3, i4, i5);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
    }
}
