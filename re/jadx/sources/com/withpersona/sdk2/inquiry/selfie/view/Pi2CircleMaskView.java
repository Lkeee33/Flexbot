package com.withpersona.sdk2.inquiry.selfie.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.room.QueryInterceptorDatabase$$ExternalSyntheticLambda0;
import com.withpersona.sdk2.inquiry.selfie.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: Pi2CircleMaskView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/view/Pi2CircleMaskView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Pi2CircleMaskView extends View {
    private static final long ANIMATION_DURATION = 500;
    private static final float DEFAULT_SIZE = 0.4f;
    private static final float MAX_SCALE = 5.0f;
    private static final float MIN_SCALE = 1.0f;
    public final Paint clearPaint;
    public Bitmap mask;
    public final int maskColor;
    public final Paint paint;
    public final float size;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2CircleMaskView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2CircleMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pi2CircleMaskView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint(7);
        Paint paint = new Paint(1);
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.clearPaint = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Pi2CircleMaskView, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.size = typedArrayObtainStyledAttributes.getFloat(R$styleable.Pi2CircleMaskView_pi2CircleSize, 0.4f);
            this.maskColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Pi2CircleMaskView_pi2MaskColor, -16777216);
            typedArrayObtainStyledAttributes.recycle();
            setWillNotDraw(false);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ Pi2CircleMaskView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    public static void close$default(Pi2CircleMaskView pi2CircleMaskView, boolean z2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if (z2) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = pi2CircleMaskView.animate();
            viewPropertyAnimatorAnimate.setDuration(MathKt__MathJVMKt.roundToLong((Math.abs(pi2CircleMaskView.getScaleX() - 1.0f) / 4.0f) * 500));
            viewPropertyAnimatorAnimate.scaleX(1.0f);
            viewPropertyAnimatorAnimate.scaleY(1.0f);
            viewPropertyAnimatorAnimate.withEndAction(new QueryInterceptorDatabase$$ExternalSyntheticLambda0(function0, 2));
            viewPropertyAnimatorAnimate.start();
            return;
        }
        pi2CircleMaskView.getAnimation().cancel();
        pi2CircleMaskView.setScaleX(1.0f);
        pi2CircleMaskView.setScaleY(1.0f);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$5$lambda$4(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Bitmap bitmap;
        Bitmap bitmap2 = this.mask;
        if (bitmap2 != null && !bitmap2.isRecycled() && (bitmap = this.mask) != null) {
            bitmap.recycle();
        }
        this.mask = null;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmapCreateBitmap = this.mask;
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            canvas2.drawColor(this.maskColor);
            canvas2.drawCircle(canvas2.getWidth() / 2.0f, canvas2.getHeight() / 2.0f, this.size * Math.min(canvas2.getWidth(), canvas2.getHeight()), this.clearPaint);
            this.mask = bitmapCreateBitmap;
        } else {
            if (bitmapCreateBitmap.getWidth() != getWidth() || bitmapCreateBitmap.getHeight() != getHeight()) {
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas3 = new Canvas(bitmapCreateBitmap);
                canvas3.drawColor(this.maskColor);
                canvas3.drawCircle(canvas3.getWidth() / 2.0f, canvas3.getHeight() / 2.0f, this.size * Math.min(canvas3.getWidth(), canvas3.getHeight()), this.clearPaint);
                this.mask = bitmapCreateBitmap;
            }
        }
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.paint);
    }
}
