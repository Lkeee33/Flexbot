package com.amazon.rabbit.activityhub.standingsV3.details.workhistory.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.standingsV3.details.workhistory.WorkHistoryGraphViewState;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;
import com.amazon.rabbit.lapin.presentation.view.ViewUtils;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: WorkHistoryBubble.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\rJ>\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H\u0002J(\u0010(\u001a\u00020'2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#2\u0006\u0010)\u001a\u00020*2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-H\u0002J\u0006\u0010.\u001a\u00020\u001dR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/chart/WorkHistoryBubble;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRef", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "anchorX", "", "anchorY", "chartWidth", "charHeight", ViewProps.FOREGROUND_COLOR, ViewProps.BACKGROUND_COLOR, "bubbleTailHeight", "strokeWidth", "bubbleRadius", "bubblePadding", "fillPaint", "Landroid/graphics/Paint;", "strokePaint", "showBubble", "", "x", "y", "width", "height", "node", "Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryNode;", "listener", "Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/chart/WorkHistoryEntryListener;", "createSimpleMessageView", "Landroid/view/View;", "createViewWithKeyFactorLink", "entry", "Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryEntry;", "anchorView", "isBelowBubble", "", "hideBubble", "Companion", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkHistoryBubble extends LinearLayout {
    public static final float BUBBLE_RATIO = 0.9f;
    private float anchorX;
    private float anchorY;
    private final int backgroundColor;
    private final float bubblePadding;
    private final float bubbleRadius;
    private final float bubbleTailHeight;
    private float charHeight;
    private float chartWidth;
    private final Paint fillPaint;
    private final int foregroundColor;
    private final Paint strokePaint;
    private final float strokeWidth;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkHistoryBubble(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iResolveColor = viewUtils.resolveColor(context2, R.attr.meridianThemeForegroundPrimaryDefault);
        this.foregroundColor = iResolveColor;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iResolveColor2 = viewUtils.resolveColor(context3, R.attr.meridianThemeBackgroundPrimaryDefault);
        this.backgroundColor = iResolveColor2;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.bubbleTailHeight = viewUtils.dimensionValue(context4, R.dimen.historyChartBubbleTailHeight);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.strokeWidth = viewUtils.dimensionValue(context5, R.dimen.historyChartBubbleStrokeWidth);
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        this.bubbleRadius = viewUtils.dimensionValue(context6, R.dimen.historyChartBubbleRadius);
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        this.bubblePadding = viewUtils.dimensionValue(context7, R.dimen.historyChartBubblePadding);
        Paint paint = new Paint(1);
        paint.setColor(iResolveColor2);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(iResolveColor);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(paint2.getStrokeWidth());
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.strokePaint = paint2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkHistoryBubble(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iResolveColor = viewUtils.resolveColor(context2, R.attr.meridianThemeForegroundPrimaryDefault);
        this.foregroundColor = iResolveColor;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iResolveColor2 = viewUtils.resolveColor(context3, R.attr.meridianThemeBackgroundPrimaryDefault);
        this.backgroundColor = iResolveColor2;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.bubbleTailHeight = viewUtils.dimensionValue(context4, R.dimen.historyChartBubbleTailHeight);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.strokeWidth = viewUtils.dimensionValue(context5, R.dimen.historyChartBubbleStrokeWidth);
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        this.bubbleRadius = viewUtils.dimensionValue(context6, R.dimen.historyChartBubbleRadius);
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        this.bubblePadding = viewUtils.dimensionValue(context7, R.dimen.historyChartBubblePadding);
        Paint paint = new Paint(1);
        paint.setColor(iResolveColor2);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(iResolveColor);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(paint2.getStrokeWidth());
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.strokePaint = paint2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkHistoryBubble(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iResolveColor = viewUtils.resolveColor(context2, R.attr.meridianThemeForegroundPrimaryDefault);
        this.foregroundColor = iResolveColor;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iResolveColor2 = viewUtils.resolveColor(context3, R.attr.meridianThemeBackgroundPrimaryDefault);
        this.backgroundColor = iResolveColor2;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.bubbleTailHeight = viewUtils.dimensionValue(context4, R.dimen.historyChartBubbleTailHeight);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.strokeWidth = viewUtils.dimensionValue(context5, R.dimen.historyChartBubbleStrokeWidth);
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        this.bubbleRadius = viewUtils.dimensionValue(context6, R.dimen.historyChartBubbleRadius);
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        this.bubblePadding = viewUtils.dimensionValue(context7, R.dimen.historyChartBubblePadding);
        Paint paint = new Paint(1);
        paint.setColor(iResolveColor2);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(iResolveColor);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(paint2.getStrokeWidth());
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.strokePaint = paint2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkHistoryBubble(Context context, AttributeSet attrs, int i2, int i3) {
        super(context, attrs, i2, i3);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iResolveColor = viewUtils.resolveColor(context2, R.attr.meridianThemeForegroundPrimaryDefault);
        this.foregroundColor = iResolveColor;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iResolveColor2 = viewUtils.resolveColor(context3, R.attr.meridianThemeBackgroundPrimaryDefault);
        this.backgroundColor = iResolveColor2;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.bubbleTailHeight = viewUtils.dimensionValue(context4, R.dimen.historyChartBubbleTailHeight);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.strokeWidth = viewUtils.dimensionValue(context5, R.dimen.historyChartBubbleStrokeWidth);
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        this.bubbleRadius = viewUtils.dimensionValue(context6, R.dimen.historyChartBubbleRadius);
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        this.bubblePadding = viewUtils.dimensionValue(context7, R.dimen.historyChartBubblePadding);
        Paint paint = new Paint(1);
        paint.setColor(iResolveColor2);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(iResolveColor);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(paint2.getStrokeWidth());
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.strokePaint = paint2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void anchorView(boolean isBelowBubble) {
        float f2 = this.chartWidth;
        setX((this.anchorX / f2) * 0.100000024f * f2);
        float height = this.anchorY;
        if (!isBelowBubble) {
            height -= getHeight();
        }
        setY(height);
        final float y2 = isBelowBubble ? 0.0f : this.anchorY - getY();
        final float x2 = this.anchorX - getX();
        float f3 = (this.strokeWidth * 2.0f) + this.bubbleTailHeight;
        float f4 = (isBelowBubble ? f3 : -f3) + y2;
        final Path path = new Path();
        path.moveTo(x2, y2);
        path.lineTo(x2 + f3, f4);
        path.lineTo(x2 - f3, f4);
        path.lineTo(x2, y2);
        float f5 = this.bubbleTailHeight;
        if (!isBelowBubble) {
            f5 = -f5;
        }
        final float f6 = y2 + f5;
        float f7 = this.strokeWidth * 0.5f;
        final RectF rectF = new RectF(f7, isBelowBubble ? this.bubbleTailHeight : f7, getWidth() - f7, getHeight() - (isBelowBubble ? f7 : this.bubbleTailHeight));
        setBackground(new Drawable() { // from class: com.amazon.rabbit.activityhub.standingsV3.details.workhistory.chart.WorkHistoryBubble$anchorView$drawable$1
            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                canvas.drawRoundRect(rectF, this.bubbleRadius, this.bubbleRadius, this.fillPaint);
                canvas.drawRoundRect(rectF, this.bubbleRadius, this.bubbleRadius, this.strokePaint);
                canvas.drawPath(path, this.fillPaint);
                float f8 = x2;
                canvas.drawLine(f8, y2, f8 - this.bubbleTailHeight, f6, this.strokePaint);
                float f9 = x2;
                canvas.drawLine(f9, y2, this.bubbleTailHeight + f9, f6, this.strokePaint);
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int alpha) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }
        });
    }

    private final View createSimpleMessageView(Context context, WorkHistoryGraphViewState.WorkHistoryNode node) {
        View viewInflate = View.inflate(context, R.layout.view_activityhub_work_history_bubble_label, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.amazon.rabbit.lapin.presentation.view.MarkdownTextView");
        MarkdownTextView markdownTextView = (MarkdownTextView) viewInflate;
        markdownTextView.setText(node.getLabel());
        return markdownTextView;
    }

    private final View createViewWithKeyFactorLink(Context context, final WorkHistoryGraphViewState.WorkHistoryNode node, final WorkHistoryGraphViewState.WorkHistoryEntry entry, final WorkHistoryEntryListener listener) {
        View viewInflate = View.inflate(context, R.layout.view_activityhub_work_history_bubble_label, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.amazon.rabbit.lapin.presentation.view.MarkdownTextView");
        MarkdownTextView markdownTextView = (MarkdownTextView) viewInflate;
        markdownTextView.setText(entry.getMessage());
        MarkdownTextView.setHyperlink$default(markdownTextView, entry.getLink(), false, false, new View.OnClickListener() { // from class: com.amazon.rabbit.activityhub.standingsV3.details.workhistory.chart.WorkHistoryBubble$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.entryClicked(node, entry);
            }
        }, 6, null);
        return markdownTextView;
    }

    public final void hideBubble() {
        setVisibility(8);
    }

    public final void showBubble(Context context, float x2, float y2, float width, float height, WorkHistoryGraphViewState.WorkHistoryNode node, WorkHistoryEntryListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(listener, "listener");
        removeAllViews();
        getLayoutParams().width = (int) (0.9f * width);
        this.anchorX = x2;
        this.anchorY = y2;
        this.chartWidth = width;
        this.charHeight = height;
        final boolean z2 = y2 < height / ((float) 2);
        int i2 = (int) this.bubblePadding;
        setPadding(i2, (z2 ? MathKt__MathJVMKt.roundToInt(this.bubbleTailHeight) : 0) + i2, i2, (z2 ? 0 : MathKt__MathJVMKt.roundToInt(this.bubbleTailHeight)) + i2);
        if (node.getLabel() != null) {
            addView(createSimpleMessageView(context, node));
        } else if (node.getEntries() != null) {
            WorkHistoryGraphViewState.WorkHistoryEntry[] entries = node.getEntries();
            Intrinsics.checkNotNull(entries);
            for (WorkHistoryGraphViewState.WorkHistoryEntry workHistoryEntry : entries) {
                addView(createViewWithKeyFactorLink(context, node, workHistoryEntry, listener));
            }
        }
        setVisibility(0);
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.amazon.rabbit.activityhub.standingsV3.details.workhistory.chart.WorkHistoryBubble$showBubble$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    this.this$0.anchorView(z2);
                }
            });
        } else {
            anchorView(z2);
        }
    }
}
