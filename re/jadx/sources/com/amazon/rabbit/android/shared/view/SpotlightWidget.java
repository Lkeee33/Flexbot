package com.amazon.rabbit.android.shared.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.react.uimanager.ViewProps;
import com.honeywell.aidc.BarcodeReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpotlightWidget.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J3\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u00012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\rJ\b\u0010'\u001a\u00020\u001cH\u0002J \u0010(\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0002J\b\u0010)\u001a\u00020\nH\u0002J\u0010\u0010*\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/SpotlightWidget;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ViewProps.PADDING, "", "getPadding", "()F", "setPadding", "(F)V", "value", "Landroid/graphics/PointF;", "centerPoint", "getCenterPoint", "()Landroid/graphics/PointF;", "radius", "getRadius", "clearPaint", "Landroid/graphics/Paint;", "initView", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "setAnchor", "view", "centerX", "centerY", "(Landroid/view/View;Ljava/lang/Float;FF)V", "setCenterPoint", BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER, "createPaint", "getRelativeViewCenter", "getStatusBarHeight", "convertToDp", "Companion", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpotlightWidget extends View {
    private static final float DEFAULT_SPOTLIGHT_PADDING = 16.0f;
    private PointF centerPoint;
    private Paint clearPaint;
    private float padding;
    private float radius;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightWidget(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.centerPoint = new PointF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightWidget(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.centerPoint = new PointF();
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightWidget(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.centerPoint = new PointF();
        initView();
    }

    private final float convertToDp(float value) {
        return TypedValue.applyDimension(1, value, getResources().getDisplayMetrics());
    }

    private final void createPaint() {
        Paint paint = new Paint(1);
        this.clearPaint = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    private final PointF getRelativeViewCenter(View view, float centerX, float centerY) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getRootView().getLocationOnScreen(iArr2);
        return new PointF((view.getWidth() * centerX) + (iArr[0] - iArr2[0]), (view.getHeight() * centerY) + ((iArr[1] - iArr2[1]) - getStatusBarHeight()));
    }

    private final int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final void initView() {
        this.padding = convertToDp(16.0f);
    }

    public static /* synthetic */ void setAnchor$default(SpotlightWidget spotlightWidget, View view, Float f2, float f3, float f4, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f2 = null;
        }
        if ((i2 & 4) != 0) {
            f3 = 0.5f;
        }
        if ((i2 & 8) != 0) {
            f4 = 0.5f;
        }
        spotlightWidget.setAnchor(view, f2, f3, f4);
    }

    public final PointF getCenterPoint() {
        return this.centerPoint;
    }

    public final float getPadding() {
        return this.padding;
    }

    public final float getRadius() {
        return this.radius;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f2 = this.radius;
        if (f2 > 0.0f) {
            PointF pointF = this.centerPoint;
            float f3 = pointF.x;
            float f4 = pointF.y;
            Paint paint = this.clearPaint;
            Paint paint2 = null;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearPaint");
                paint = null;
            }
            canvas.drawCircle(f3, f4, f2, paint);
            PointF pointF2 = this.centerPoint;
            float f5 = pointF2.x;
            float f6 = pointF2.y;
            float f7 = this.radius;
            Paint paint3 = this.clearPaint;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearPaint");
            } else {
                paint2 = paint3;
            }
            canvas.drawCircle(f5, f6, f7, paint2);
        }
    }

    public final void setAnchor(View view, Float radius, float centerX, float centerY) {
        Intrinsics.checkNotNullParameter(view, "view");
        PointF relativeViewCenter = getRelativeViewCenter(view, centerX, centerY);
        if (Intrinsics.areEqual(radius, 0.0f)) {
            radius = null;
        }
        setCenterPoint(relativeViewCenter, radius != null ? radius.floatValue() : (Math.max(view.getWidth(), view.getHeight()) / 2.0f) + this.padding);
    }

    public final void setCenterPoint(PointF center, float radius) {
        Intrinsics.checkNotNullParameter(center, "center");
        this.centerPoint = center;
        this.radius = radius;
        createPaint();
        postInvalidate();
    }

    public final void setPadding(float f2) {
        this.padding = f2;
    }
}
