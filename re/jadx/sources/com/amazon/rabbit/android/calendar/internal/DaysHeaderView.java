package com.amazon.rabbit.android.calendar.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes28.dex */
public class DaysHeaderView extends LinearLayout {
    private Calendar mCalendar;
    private int mDaysHeaderTextApperance;
    private int mFirstDayOfWeek;

    public DaysHeaderView(Context context) {
        super(context);
        initView(null, 0);
    }

    public DaysHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(attributeSet, 0);
    }

    public DaysHeaderView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        initView(attributeSet, i2);
    }

    public void initDaysHeaderSection() {
        setWeightSum(7.0f);
        removeAllViews();
        int maximum = this.mFirstDayOfWeek;
        for (int minimum = this.mCalendar.getMinimum(7); minimum <= this.mCalendar.getMaximum(7); minimum++) {
            this.mCalendar.set(7, maximum);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            TextView textView = new TextView(getContext());
            textView.setLayoutParams(layoutParams);
            textView.setGravity(1);
            textView.setTextAppearance(getContext(), this.mDaysHeaderTextApperance);
            textView.setText(this.mCalendar.getDisplayName(7, 1, Locale.getDefault()).substring(0, 1));
            maximum = (maximum + 1) % this.mCalendar.getMaximum(7);
            addView(textView);
        }
    }

    public void initView(AttributeSet attributeSet, int i2) {
        setOrientation(0);
        Calendar calendar = Calendar.getInstance();
        this.mCalendar = calendar;
        this.mFirstDayOfWeek = calendar.getFirstDayOfWeek();
        initDaysHeaderSection();
    }

    public void setDaysHeaderTextApperance(int i2) {
        this.mDaysHeaderTextApperance = i2;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setTextAppearance(getContext(), i2);
            }
        }
    }

    public void setFirstDayOfWeek(int i2) {
        this.mFirstDayOfWeek = i2;
        initDaysHeaderSection();
    }

    public void setTypeface(Typeface typeface) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setTypeface(typeface);
            }
        }
    }
}
