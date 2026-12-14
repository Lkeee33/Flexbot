package com.amazon.rabbit.android.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarViewPager extends ViewPager {
    public CalendarViewPager(Context context) {
        super(context);
    }

    public CalendarViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i2, int i3) {
        int iMax = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.measure(i2, View.MeasureSpec.makeMeasureSpec(0, 0));
            iMax = Math.max(iMax, childAt.getMeasuredHeight());
        }
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
    }
}
