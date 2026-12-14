package com.amazon.rabbit.androidPokedexLibrary.presentation.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.android.presentation.bulletlist.RDSBulletListKt;
import com.amazon.rabbit.androidPokedexLibrary.R;
import com.honeywell.aidc.BarcodeReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpotlightView.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001aR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/SpotlightView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "spotlightCenterX", "", "spotlightCenterY", "spotlightR", "spotlightDimensionsReady", "", "dispatchDraw", "", "canvas", "Landroid/graphics/Canvas;", "createWindowFrame", "drawTransparentOverlayBackground", "drawSpotlightStroke", "drawSpotlight", "updateSpotlight", BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER, "Landroid/graphics/PointF;", "radius", "updateSpotlight$AndroidPokedexLibrary_release", "Companion", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpotlightView extends RelativeLayout {
    public static final float DEFAULT_SPOTLIGHT_CENTER_R = 100.0f;
    public static final float DEFAULT_SPOTLIGHT_CENTER_X = 100.0f;
    public static final float DEFAULT_SPOTLIGHT_CENTER_Y = 100.0f;
    public static final double OVERLAY_BACKGROUND_ALPHA = 178.5d;
    private float spotlightCenterX;
    private float spotlightCenterY;
    private boolean spotlightDimensionsReady;
    private float spotlightR;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.spotlightCenterX = 100.0f;
        this.spotlightCenterY = 100.0f;
        this.spotlightR = 100.0f;
    }

    private final void createWindowFrame(Canvas canvas) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        drawTransparentOverlayBackground(canvas2);
        if (this.spotlightDimensionsReady) {
            drawSpotlightStroke(canvas2);
            drawSpotlight(canvas2);
        }
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
    }

    private final void drawSpotlight(Canvas canvas) {
        Paint paint = new Paint(1);
        paint.setColor(ContextCompat.getColor(getContext(), R.color.white));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        canvas.drawCircle(this.spotlightCenterX, this.spotlightCenterY, this.spotlightR, paint);
    }

    private final void drawSpotlightStroke(Canvas canvas) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setColor(RDSBulletListKt.themeColor(context, R.attr.meridianThemeForegroundAccentDefault));
        paint.setStrokeWidth(getResources().getDimensionPixelSize(R.dimen.margin_small));
        canvas.drawCircle(this.spotlightCenterX, this.spotlightCenterY, this.spotlightR, paint);
    }

    private final void drawTransparentOverlayBackground(Canvas canvas) {
        Paint paint = new Paint(1);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        paint.setColor(ContextCompat.getColor(getContext(), R.color.meridianGray800));
        paint.setAlpha(178);
        canvas.drawRect(rectF, paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        getLayoutParams().width = -1;
        getLayoutParams().height = -1;
        createWindowFrame(canvas);
    }

    public final void updateSpotlight$AndroidPokedexLibrary_release(PointF center, float radius) {
        Intrinsics.checkNotNullParameter(center, "center");
        this.spotlightCenterX = center.x;
        this.spotlightCenterY = center.y;
        this.spotlightR = radius;
        this.spotlightDimensionsReady = true;
        invalidate();
    }
}
