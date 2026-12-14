package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrientedDrawable.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\nH\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/facebook/drawee/drawable/OrientedDrawable;", "Lcom/facebook/drawee/drawable/ForwardingDrawable;", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "rotationAngle", "", "exifOrientation", "<init>", "(Landroid/graphics/drawable/Drawable;II)V", "mRotationMatrix", "Landroid/graphics/Matrix;", "getMRotationMatrix$annotations", "()V", "tempMatrix", "tempRectF", "Landroid/graphics/RectF;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getIntrinsicWidth", "getIntrinsicHeight", "onBoundsChange", "bounds", "Landroid/graphics/Rect;", "getTransform", ViewProps.TRANSFORM, "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrientedDrawable extends ForwardingDrawable {
    private final int exifOrientation;
    public final Matrix mRotationMatrix;
    private final int rotationAngle;
    private final Matrix tempMatrix;
    private final RectF tempRectF;

    public OrientedDrawable(Drawable drawable, int i2) {
        this(drawable, i2, 0, 4, null);
    }

    public OrientedDrawable(Drawable drawable, int i2, int i3) {
        super(drawable);
        this.mRotationMatrix = new Matrix();
        this.rotationAngle = i2 - (i2 % 90);
        this.exifOrientation = (i3 < 0 || i3 > 8) ? 0 : i3;
        this.tempMatrix = new Matrix();
        this.tempRectF = new RectF();
    }

    public /* synthetic */ OrientedDrawable(Drawable drawable, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, i2, (i4 & 4) != 0 ? 0 : i3);
    }

    @VisibleForTesting
    public static /* synthetic */ void getMRotationMatrix$annotations() {
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.rotationAngle <= 0 && ((i2 = this.exifOrientation) == 0 || i2 == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.mRotationMatrix);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i2 = this.exifOrientation;
        return (i2 == 5 || i2 == 7 || this.rotationAngle % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i2 = this.exifOrientation;
        return (i2 == 5 || i2 == 7 || this.rotationAngle % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, com.facebook.drawee.drawable.TransformCallback
    public void getTransform(Matrix transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        getParentTransform(transform);
        if (this.mRotationMatrix.isIdentity()) {
            return;
        }
        transform.preConcat(this.mRotationMatrix);
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        int i2;
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        int i3 = this.rotationAngle;
        if (i3 <= 0 && ((i2 = this.exifOrientation) == 0 || i2 == 1)) {
            current.setBounds(bounds);
            return;
        }
        int i4 = this.exifOrientation;
        if (i4 == 2) {
            this.mRotationMatrix.setScale(-1.0f, 1.0f);
        } else if (i4 == 7) {
            this.mRotationMatrix.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            this.mRotationMatrix.postScale(-1.0f, 1.0f);
        } else if (i4 == 4) {
            this.mRotationMatrix.setScale(1.0f, -1.0f);
        } else if (i4 != 5) {
            this.mRotationMatrix.setRotate(i3, bounds.centerX(), bounds.centerY());
        } else {
            this.mRotationMatrix.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            this.mRotationMatrix.postScale(1.0f, -1.0f);
        }
        this.tempMatrix.reset();
        this.mRotationMatrix.invert(this.tempMatrix);
        this.tempRectF.set(bounds);
        this.tempMatrix.mapRect(this.tempRectF);
        RectF rectF = this.tempRectF;
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
