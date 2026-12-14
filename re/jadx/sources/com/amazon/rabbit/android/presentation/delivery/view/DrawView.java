package com.amazon.rabbit.android.presentation.delivery.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.ViewsUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class DrawView extends View {
    private static final float STROKEWIDTH = 1.0f;
    private static final int SUGGESTEDHEIGHT = 160;
    private static final float SUGGESTEDRATIO = 3.75f;
    private static final int SUGGESTEDWIDTH = 600;
    private static final String TAG = "DrawView";
    private static final int TEXT_SIZE = 72;
    private boolean allowDraw;
    private Paint backgroundPaint;
    private RectF bgRect;
    private final int cornerRadius;
    private int endX;
    private int endY;
    private Paint linePaint;
    private Paint paint;
    private Path path;
    private List<DrawPoint> points;
    private boolean showText;
    private int startX;
    private int startY;
    private final String text;
    private Paint textPaint;

    public DrawView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.path = new Path();
        this.paint = new Paint();
        this.linePaint = new Paint();
        this.backgroundPaint = new Paint();
        this.textPaint = new Paint();
        this.points = new ArrayList();
        this.allowDraw = true;
        this.showText = false;
        this.bgRect = new RectF();
        this.paint.setColor(ContextCompat.getColor(context, ViewsUtil.getResourceAttributeValue(context, R.attr.meridianThemeForegroundPrimaryDefault, R.color.meridianSquidInk)));
        Paint paint = this.paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint.setStrokeWidth(1.0f);
        this.backgroundPaint.setStyle(Paint.Style.FILL);
        this.backgroundPaint.setColor(ContextCompat.getColor(context, ViewsUtil.getResourceAttributeValue(context, R.attr.meridianThemeBackgroundPrimaryDefault, R.color.meridianGray0)));
        this.cornerRadius = (int) getResources().getDimension(R.dimen.corner_radius);
        this.text = getResources().getString(R.string.signature_background_instruction);
        this.textPaint.setTextSize(72.0f);
        this.textPaint.setColor(ContextCompat.getColor(context, ViewsUtil.getResourceAttributeValue(context, R.attr.meridianThemeForegroundAccentDefault, R.color.meridianRabbit500)));
        this.textPaint.setTextAlign(Paint.Align.CENTER);
        this.linePaint.setStyle(style);
        this.linePaint.setColor(ContextCompat.getColor(context, ViewsUtil.getResourceAttributeValue(context, R.attr.meridianThemeForegroundSecondaryDefault, R.color.meridianGray500)));
        clearPath();
    }

    private void refreshDrawMath(int i2, int i3) {
        this.startX = 1;
        this.startY = 1;
        this.endX = i2 - 2;
        this.endY = i3 - 2;
        float f2 = i2;
        float f3 = i3;
        if (f2 / f3 > SUGGESTEDRATIO) {
            int i4 = (int) (f3 * SUGGESTEDRATIO);
            int i5 = (i2 - i4) / 2;
            this.startX = i5;
            this.endX = i5 + i4;
            this.endY = i3;
        } else {
            int i6 = (int) (f2 / SUGGESTEDRATIO);
            int i7 = (i3 - i6) / 2;
            this.startY = i7;
            this.endY = i7 + i6;
            this.endX = i2;
        }
        this.bgRect.set(this.startX, this.startY, this.endX, this.endY);
    }

    private DrawPoint screenToStandard(float f2, float f3) {
        float f4 = f2 - this.startX;
        float f5 = f3 - this.startY;
        float suggestedMinimumWidth = getSuggestedMinimumWidth() / (this.endX - this.startX);
        return new DrawPoint(f4 * suggestedMinimumWidth, f5 * suggestedMinimumWidth);
    }

    public void clearPath() {
        this.path = new Path();
        this.points.clear();
    }

    public boolean getAllowDraw() {
        return this.allowDraw;
    }

    public List<DrawPoint> getDrawPoints() {
        return Collections.unmodifiableList(this.points);
    }

    public RectF getDrawingBounds() {
        RectF rectF = new RectF();
        this.path.computeBounds(rectF, true);
        return rectF;
    }

    public RectF getScreenBounds() {
        return new RectF(this.startX, this.startY, this.endX, this.endY);
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return 160;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return 600;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.paint.setStrokeWidth(((this.endX - this.startX) * 1.0f) / 600.0f);
        RectF rectF = this.bgRect;
        int i2 = this.cornerRadius;
        canvas.drawRoundRect(rectF, i2, i2, this.backgroundPaint);
        if (this.showText && this.path.isEmpty()) {
            canvas.drawText(this.text, (this.endX - this.startX) / 2.0f, (this.endY - this.startY) / 2.0f, this.textPaint);
        } else {
            canvas.drawPath(this.path, this.paint);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        refreshDrawMath(i2, i3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.allowDraw) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.path.moveTo(motionEvent.getX(), motionEvent.getY());
            this.points.add(DrawPoint.breakPoint());
        } else {
            this.path.lineTo(motionEvent.getX(), motionEvent.getY());
        }
        this.points.add(screenToStandard(motionEvent.getX(), motionEvent.getY()));
        invalidate();
        return true;
    }

    public void setAllowDraw(boolean z2) {
        this.allowDraw = z2;
    }

    public void setDrawPoints(List<DrawPoint> list) {
        refreshDrawMath(getWidth(), getHeight());
        this.points = new ArrayList(list.size());
        clearPath();
        Iterator<DrawPoint> it = list.iterator();
        while (true) {
            boolean z2 = true;
            while (true) {
                if (!it.hasNext()) {
                    invalidate();
                    return;
                }
                DrawPoint next = it.next();
                this.points.add(next);
                if (next.isBreak) {
                    break;
                }
                float f2 = next.x;
                float f3 = next.y;
                int i2 = this.startX;
                float f4 = f2 + i2;
                float f5 = f3 + this.startY;
                float f6 = (this.endX - i2) / 600.0f;
                float f7 = f4 * f6;
                float f8 = f5 * f6;
                if (z2) {
                    this.path.moveTo(f7, f8);
                    z2 = false;
                } else {
                    this.path.lineTo(f7, f8);
                }
            }
        }
    }

    public void setShowText(boolean z2) {
        this.showText = z2;
    }
}
