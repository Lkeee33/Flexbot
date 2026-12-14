package com.amazon.rabbit.activityhub.presentation.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.R;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.webrtc.RenderSynchronizer$$ExternalSyntheticLambda2;
import qrcode.color.Colors;

/* JADX INFO: compiled from: CustomSeekBar.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\u001bH\u0002J\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0019J\u0010\u0010!\u001a\u00020\u001b2\b\b\u0001\u0010\"\u001a\u00020\u0007J\u0010\u0010#\u001a\u00020\u001b2\b\b\u0001\u0010\"\u001a\u00020\u0007J\u0016\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0014J\u0016\u0010'\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0014J\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u0007J(\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0014J0\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/amazon/rabbit/activityhub/presentation/view/CustomSeekBar;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "trackView", "Landroid/view/View;", "progressView", "trackDrawable", "Landroid/graphics/drawable/GradientDrawable;", "progressDrawable", "progress", "trackColor", "progressColor", "trackCornerRadiusLeft", "", "trackCornerRadiusRight", "progressCornerRadiusLeft", "progressCornerRadiusRight", "isVertical", "", "setupClipping", "", "updateLayoutParams", "updateCornerRadii", "updateProgressDimension", "setOrientation", "vertical", "setTrackColor", "color", "setProgressColor", "setTrackCornerRadius", "leftRadius", "rightRadius", "setProgressCornerRadius", "setProgress", "value", "onSizeChanged", "w", "h", "oldw", "oldh", "onLayout", "changed", ViewProps.LEFT, ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomSeekBar extends FrameLayout {
    public static final int $stable = 8;
    private boolean isVertical;
    private int progress;
    private int progressColor;
    private float progressCornerRadiusLeft;
    private float progressCornerRadiusRight;
    private final GradientDrawable progressDrawable;
    private final View progressView;
    private int trackColor;
    private float trackCornerRadiusLeft;
    private float trackCornerRadiusRight;
    private final GradientDrawable trackDrawable;
    private final View trackView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSeekBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSeekBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.trackColor = -3355444;
        this.progressColor = Colors.BLUE;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CustomSeekBar, i2, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.trackColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomSeekBar_trackColor, -3355444);
                this.progressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomSeekBar_progressColor, Colors.BLUE);
                this.trackCornerRadiusLeft = typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomSeekBar_trackCornerRadiusLeft, 0.0f);
                this.trackCornerRadiusRight = typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomSeekBar_trackCornerRadiusRight, 0.0f);
                this.progressCornerRadiusLeft = typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomSeekBar_progressCornerRadiusLeft, 0.0f);
                this.progressCornerRadiusRight = typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomSeekBar_progressCornerRadiusRight, 0.0f);
                this.progress = typedArrayObtainStyledAttributes.getInteger(R.styleable.CustomSeekBar_progress, 0);
                this.isVertical = typedArrayObtainStyledAttributes.getInt(R.styleable.CustomSeekBar_orientation, 0) == 1;
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.trackColor);
        gradientDrawable.setShape(0);
        this.trackDrawable = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(this.progressColor);
        gradientDrawable2.setShape(0);
        this.progressDrawable = gradientDrawable2;
        View view = new View(context);
        view.setBackground(gradientDrawable);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.trackView = view;
        View view2 = new View(context);
        view2.setBackground(gradientDrawable2);
        view2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.progressView = view2;
        setClipChildren(true);
        setClipToPadding(true);
        setupClipping();
        addView(view);
        addView(view2);
        updateLayoutParams();
        updateCornerRadii();
        post(new RenderSynchronizer$$ExternalSyntheticLambda2(this, 4));
    }

    public /* synthetic */ CustomSeekBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void setupClipping() {
        this.progressView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.amazon.rabbit.activityhub.presentation.view.CustomSeekBar.setupClipping.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                float[] fArr = CustomSeekBar.this.isVertical ? new float[]{CustomSeekBar.this.trackCornerRadiusLeft, CustomSeekBar.this.trackCornerRadiusLeft, CustomSeekBar.this.trackCornerRadiusLeft, CustomSeekBar.this.trackCornerRadiusLeft, CustomSeekBar.this.trackCornerRadiusRight, CustomSeekBar.this.trackCornerRadiusRight, CustomSeekBar.this.trackCornerRadiusRight, CustomSeekBar.this.trackCornerRadiusRight} : new float[]{CustomSeekBar.this.trackCornerRadiusLeft, CustomSeekBar.this.trackCornerRadiusLeft, CustomSeekBar.this.trackCornerRadiusRight, CustomSeekBar.this.trackCornerRadiusRight, CustomSeekBar.this.trackCornerRadiusRight, CustomSeekBar.this.trackCornerRadiusRight, CustomSeekBar.this.trackCornerRadiusLeft, CustomSeekBar.this.trackCornerRadiusLeft};
                Path path = new Path();
                path.addRoundRect(new RectF(0.0f, 0.0f, CustomSeekBar.this.trackView.getWidth(), CustomSeekBar.this.trackView.getHeight()), fArr, Path.Direction.CW);
                outline.setPath(path);
            }
        });
        this.progressView.setClipToOutline(true);
    }

    private final void updateCornerRadii() {
        if (this.isVertical) {
            GradientDrawable gradientDrawable = this.trackDrawable;
            float f2 = this.trackCornerRadiusLeft;
            float f3 = this.trackCornerRadiusRight;
            gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, f3, f3, f3, f3});
            GradientDrawable gradientDrawable2 = this.progressDrawable;
            float f4 = this.progressCornerRadiusLeft;
            float f5 = this.progressCornerRadiusRight;
            gradientDrawable2.setCornerRadii(new float[]{f4, f4, f4, f4, f5, f5, f5, f5});
            return;
        }
        GradientDrawable gradientDrawable3 = this.trackDrawable;
        float f6 = this.trackCornerRadiusLeft;
        float f7 = this.trackCornerRadiusRight;
        gradientDrawable3.setCornerRadii(new float[]{f6, f6, f7, f7, f7, f7, f6, f6});
        GradientDrawable gradientDrawable4 = this.progressDrawable;
        float f8 = this.progressCornerRadiusLeft;
        float f9 = this.progressCornerRadiusRight;
        gradientDrawable4.setCornerRadii(new float[]{f8, f8, f9, f9, f9, f9, f8, f8});
    }

    private final void updateLayoutParams() {
        this.trackView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        View view = this.progressView;
        boolean z2 = this.isVertical;
        view.setLayoutParams(new FrameLayout.LayoutParams(z2 ? -1 : 0, z2 ? 0 : -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProgressDimension() {
        int height = (int) ((this.progress / 100.0f) * (this.isVertical ? getHeight() : getWidth()));
        View view = this.progressView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.isVertical) {
            layoutParams2.width = -1;
            layoutParams2.height = height;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
        } else {
            layoutParams2.width = height;
            layoutParams2.height = -1;
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
        }
        view.setLayoutParams(layoutParams2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            updateProgressDimension();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w2, int h2, int oldw, int oldh) {
        super.onSizeChanged(w2, h2, oldw, oldh);
        if (w2 <= 0 || h2 <= 0) {
            return;
        }
        updateProgressDimension();
    }

    public final void setOrientation(boolean vertical) {
        if (this.isVertical != vertical) {
            this.isVertical = vertical;
            updateLayoutParams();
            updateCornerRadii();
            updateProgressDimension();
            setupClipping();
        }
    }

    public final void setProgress(int value) {
        int iCoerceIn = RangesKt___RangesKt.coerceIn(value, 0, 100);
        if (this.progress != iCoerceIn) {
            this.progress = iCoerceIn;
            if (getWidth() <= 0 || getHeight() <= 0) {
                return;
            }
            updateProgressDimension();
            this.progressView.invalidate();
        }
    }

    public final void setProgressColor(@ColorInt int color) {
        this.progressColor = color;
        this.progressDrawable.setColor(color);
    }

    public final void setProgressCornerRadius(float leftRadius, float rightRadius) {
        this.progressCornerRadiusLeft = leftRadius;
        this.progressCornerRadiusRight = rightRadius;
        updateCornerRadii();
        setupClipping();
    }

    public final void setTrackColor(@ColorInt int color) {
        this.trackColor = color;
        this.trackDrawable.setColor(color);
    }

    public final void setTrackCornerRadius(float leftRadius, float rightRadius) {
        this.trackCornerRadiusLeft = leftRadius;
        this.trackCornerRadiusRight = rightRadius;
        updateCornerRadii();
        setupClipping();
    }
}
