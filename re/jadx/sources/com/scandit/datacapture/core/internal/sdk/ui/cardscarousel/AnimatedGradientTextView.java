package com.scandit.datacapture.core.internal.sdk.ui.cardscarousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/AnimatedGradientTextView;", "Landroid/widget/TextView;", "Landroid/graphics/drawable/Animatable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class AnimatedGradientTextView extends TextView implements Animatable {

    @Deprecated
    public static final long ANIMATION_DURATION = 2500;

    @Deprecated
    public static final long FPS = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f7078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearGradient f7079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f7081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnimatedGradientTextView$updater$1 f7084g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimatedGradientTextView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimatedGradientTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedGradientTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7078a = new Paint(1);
        this.f7081d = new Matrix();
        setWillNotDraw(false);
        this.f7084g = new AnimatedGradientTextView$updater$1(this);
    }

    public /* synthetic */ AnimatedGradientTextView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f7083f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        CharSequence text = getText();
        if (text == null || text.length() == 0 || this.f7079b == null) {
            return;
        }
        Matrix matrix = this.f7081d;
        matrix.reset();
        matrix.setTranslate(this.f7080c * getWidth(), 0.0f);
        LinearGradient linearGradient = this.f7079b;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
        canvas.drawText(getText().toString(), 0.0f, getBaseline(), this.f7078a);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        float width = getWidth();
        int currentTextColor = getCurrentTextColor();
        int iArgb = Color.argb(64, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor));
        int currentTextColor2 = getCurrentTextColor();
        int iArgb2 = Color.argb(255, Color.red(currentTextColor2), Color.green(currentTextColor2), Color.blue(currentTextColor2));
        int currentTextColor3 = getCurrentTextColor();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, width, 0.0f, new int[]{iArgb, iArgb2, Color.argb(64, Color.red(currentTextColor3), Color.green(currentTextColor3), Color.blue(currentTextColor3))}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.f7079b = linearGradient;
        Paint paint = this.f7078a;
        paint.setShader(linearGradient);
        paint.setTextSize(getTextSize());
        paint.setTypeface(getTypeface());
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f7083f) {
            return;
        }
        this.f7083f = true;
        this.f7082e = AnimationUtils.currentAnimationTimeMillis();
        this.f7084g.run();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f7083f) {
            removeCallbacks(this.f7084g);
            this.f7083f = false;
        }
    }
}
