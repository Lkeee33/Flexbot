package org.maplibre.android.annotations;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import org.maplibre.android.R$styleable;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public class BubbleLayout extends LinearLayout {
    public static final float DEFAULT_STROKE_WIDTH = -1.0f;
    public final ArrowDirection arrowDirection;
    public final float arrowHeight;
    public float arrowPosition;
    public final float arrowWidth;
    public Bubble bubble;
    public final int bubbleColor;
    public final float cornersRadius;
    public final int strokeColor;
    public final float strokeWidth;

    public BubbleLayout(@NonNull Context context) {
        this(context, null, 0);
    }

    public BubbleLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleLayout(@NonNull Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.maplibre_BubbleLayout);
        this.arrowDirection = new ArrowDirection(typedArrayObtainStyledAttributes.getInt(R$styleable.maplibre_BubbleLayout_maplibre_bl_arrowDirection, 0));
        this.arrowWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_BubbleLayout_maplibre_bl_arrowWidth, convertDpToPixel(8.0f, context));
        this.arrowHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_BubbleLayout_maplibre_bl_arrowHeight, convertDpToPixel(8.0f, context));
        this.arrowPosition = typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_BubbleLayout_maplibre_bl_arrowPosition, convertDpToPixel(12.0f, context));
        this.cornersRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_BubbleLayout_maplibre_bl_cornersRadius, 0.0f);
        this.bubbleColor = typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_BubbleLayout_maplibre_bl_bubbleColor, -1);
        this.strokeWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_BubbleLayout_maplibre_bl_strokeWidth, -1.0f);
        this.strokeColor = typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_BubbleLayout_maplibre_bl_strokeColor, -7829368);
        typedArrayObtainStyledAttributes.recycle();
        initPadding();
    }

    public static float convertDpToPixel(float f2, Context context) {
        return f2 * (context.getResources().getDisplayMetrics().densityDpi / 160);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        Bubble bubble = this.bubble;
        if (bubble != null) {
            bubble.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public final void initPadding() {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i2 = this.arrowDirection.value;
        float f2 = this.arrowWidth;
        if (i2 == 0) {
            paddingLeft = (int) (paddingLeft + f2);
        } else if (i2 != 1) {
            float f3 = this.arrowHeight;
            if (i2 == 2) {
                paddingTop = (int) (paddingTop + f3);
            } else if (i2 == 3) {
                paddingBottom = (int) (paddingBottom + f3);
            }
        } else {
            paddingRight = (int) (paddingRight + f2);
        }
        float f4 = this.strokeWidth;
        if (f4 > 0.0f) {
            paddingLeft = (int) (paddingLeft + f4);
            paddingRight = (int) (paddingRight + f4);
            paddingTop = (int) (paddingTop + f4);
            paddingBottom = (int) (paddingBottom + f4);
        }
        setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        int width = getWidth();
        int height = getHeight();
        if (width < 0 || height < 0) {
            return;
        }
        float f2 = 0;
        RectF rectF = new RectF(f2, f2, width, height);
        float f3 = this.arrowPosition;
        Bubble bubble = new Bubble();
        Paint paint = new Paint(1);
        bubble.paint = paint;
        Path path = new Path();
        bubble.path = path;
        bubble.rect = rectF;
        bubble.arrowWidth = this.arrowWidth;
        bubble.arrowHeight = this.arrowHeight;
        bubble.arrowPosition = f3;
        bubble.cornersRadius = this.cornersRadius;
        paint.setColor(this.bubbleColor);
        float f4 = this.strokeWidth;
        bubble.strokeWidth = f4;
        ArrowDirection arrowDirection = this.arrowDirection;
        if (f4 > 0.0f) {
            Paint paint2 = new Paint(1);
            bubble.strokePaint = paint2;
            paint2.setColor(this.strokeColor);
            Path path2 = new Path();
            bubble.strokePath = path2;
            bubble.initPath(arrowDirection, path, f4);
            bubble.initPath(arrowDirection, path2, 0.0f);
        } else {
            bubble.initPath(arrowDirection, path, 0.0f);
        }
        this.bubble = bubble;
    }
}
