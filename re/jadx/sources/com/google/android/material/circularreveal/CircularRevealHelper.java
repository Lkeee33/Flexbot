package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.math.MathUtils;

/* JADX INFO: loaded from: classes12.dex */
public final class CircularRevealHelper {
    public static final int BITMAP_SHADER = 0;
    public static final int CLIP_PATH = 1;
    private static final boolean DEBUG = false;
    public static final int REVEAL_ANIMATOR = 2;
    public static final int STRATEGY = 2;
    public final ViewGroup delegate;

    @Nullable
    public Drawable overlayDrawable;

    @Nullable
    public CircularRevealWidget.RevealInfo revealInfo;

    @NonNull
    public final Paint scrimPaint;

    @NonNull
    public final ViewGroup view;

    public interface Delegate {
        void actualDraw(Canvas canvas);

        boolean actualIsOpaque();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CircularRevealHelper(Delegate delegate) {
        this.delegate = (ViewGroup) delegate;
        View view = (View) delegate;
        this.view = (ViewGroup) view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.scrimPaint = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.ViewGroup, com.google.android.material.circularreveal.CircularRevealHelper$Delegate] */
    public final void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        CircularRevealWidget.RevealInfo revealInfo = this.revealInfo;
        boolean z2 = revealInfo == null || revealInfo.radius == Float.MAX_VALUE;
        Paint paint = this.scrimPaint;
        ?? r1 = this.delegate;
        ViewGroup viewGroup = this.view;
        if (z2) {
            r1.actualDraw(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            r1.actualDraw(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = this.overlayDrawable;
        if (drawable == null || this.revealInfo == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = this.revealInfo.centerX - (bounds.width() / 2.0f);
        float fHeight = this.revealInfo.centerY - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        this.overlayDrawable.draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    @Nullable
    public final CircularRevealWidget.RevealInfo getRevealInfo() {
        CircularRevealWidget.RevealInfo revealInfo = this.revealInfo;
        if (revealInfo == null) {
            return null;
        }
        CircularRevealWidget.RevealInfo revealInfo2 = new CircularRevealWidget.RevealInfo(revealInfo);
        if (revealInfo2.radius == Float.MAX_VALUE) {
            float f2 = revealInfo2.centerX;
            float f3 = revealInfo2.centerY;
            ViewGroup viewGroup = this.view;
            revealInfo2.radius = MathUtils.distanceToFurthestCorner(f2, f3, 0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        }
        return revealInfo2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup, com.google.android.material.circularreveal.CircularRevealHelper$Delegate] */
    public final boolean isOpaque() {
        if (this.delegate.actualIsOpaque()) {
            CircularRevealWidget.RevealInfo revealInfo = this.revealInfo;
            if (revealInfo == null || revealInfo.radius == Float.MAX_VALUE) {
                return true;
            }
        }
        return false;
    }

    public final void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.overlayDrawable = drawable;
        this.view.invalidate();
    }

    public final void setCircularRevealScrimColor(@ColorInt int i2) {
        this.scrimPaint.setColor(i2);
        this.view.invalidate();
    }

    public final void setRevealInfo(@Nullable CircularRevealWidget.RevealInfo revealInfo) {
        ViewGroup viewGroup = this.view;
        if (revealInfo == null) {
            this.revealInfo = null;
        } else {
            CircularRevealWidget.RevealInfo revealInfo2 = this.revealInfo;
            if (revealInfo2 == null) {
                this.revealInfo = new CircularRevealWidget.RevealInfo(revealInfo);
            } else {
                float f2 = revealInfo.centerX;
                float f3 = revealInfo.centerY;
                float f4 = revealInfo.radius;
                revealInfo2.centerX = f2;
                revealInfo2.centerY = f3;
                revealInfo2.radius = f4;
            }
            if (MathUtils.geq(revealInfo.radius, MathUtils.distanceToFurthestCorner(revealInfo.centerX, revealInfo.centerY, 0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight()), 1.0E-4f)) {
                this.revealInfo.radius = Float.MAX_VALUE;
            }
        }
        viewGroup.invalidate();
    }
}
