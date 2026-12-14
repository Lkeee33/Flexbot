package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.amazon.rabbit.android.itinerary.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class StopSummaryChart extends View {
    private static Paint mBorderPaint = new Paint();
    private static Paint mFillingPaint = new Paint();
    private List<StopSummaryChartData> mData;

    public StopSummaryChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mData = new ArrayList();
    }

    private int calculateTotalValue() {
        Iterator<StopSummaryChartData> it = this.mData.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += it.next().value;
        }
        return i2;
    }

    private void drawSection(Canvas canvas, StopSummaryChartData stopSummaryChartData, int i2, int i3) {
        int height = getHeight();
        int dimension = (int) getResources().getDimension(R.dimen.itinerary_stop_summary_chart_border);
        mFillingPaint.setColor(getResources().getColor(stopSummaryChartData.fillingResId));
        mFillingPaint.setAlpha(255);
        if (stopSummaryChartData.fillingResId == stopSummaryChartData.borderResId) {
            canvas.drawRect(i2, 0.0f, i3, height, mFillingPaint);
            return;
        }
        mBorderPaint.setColor(getResources().getColor(stopSummaryChartData.borderResId));
        mBorderPaint.setAlpha(255);
        if (i2 == 0) {
            float f2 = i2 + dimension;
            canvas.drawRect(f2, dimension, i3 - dimension, height - dimension, mFillingPaint);
            canvas.drawRect(i2, 0.0f, f2, height, mBorderPaint);
        } else {
            canvas.drawRect(i2, dimension, i3 - dimension, height - dimension, mFillingPaint);
        }
        float f3 = i3;
        float f4 = height;
        canvas.drawRect(i3 - dimension, 0.0f, f3, f4, mBorderPaint);
        float f5 = i2;
        canvas.drawRect(f5, 0.0f, f3, dimension, mBorderPaint);
        canvas.drawRect(f5, height - dimension, f3, f4, mBorderPaint);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float width = getWidth() / calculateTotalValue();
        int i2 = 0;
        for (StopSummaryChartData stopSummaryChartData : this.mData) {
            int i3 = stopSummaryChartData.value;
            if (i3 > 0) {
                int i4 = (int) width;
                drawSection(canvas, stopSummaryChartData, i4 * i2, (i3 + i2) * i4);
                i2 += stopSummaryChartData.value;
            }
        }
    }

    public void setData(List<StopSummaryChartData> list) {
        this.mData = list;
        invalidate();
    }
}
