package com.amazon.rabbit.android.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.amazon.rabbit.android.calendar.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class DaysGridView extends ViewGroup {
    private int mDividerSize;
    private int mFirstViewOffset;
    protected final int sMaxNumberOfDaysInWeek;

    public DaysGridView(Context context) {
        super(context);
        this.sMaxNumberOfDaysInWeek = Calendar.getInstance().getMaximum(7);
        initView(null, 0);
    }

    public DaysGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.sMaxNumberOfDaysInWeek = Calendar.getInstance().getMaximum(7);
        initView(attributeSet, 0);
    }

    public DaysGridView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.sMaxNumberOfDaysInWeek = Calendar.getInstance().getMaximum(7);
        initView(attributeSet, i2);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void initEditMode() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 1; i2 <= 31; i2++) {
            TextView textView = new TextView(getContext());
            textView.setText("" + i2 + "%n.%n");
            textView.setGravity(17);
            textView.setTag(R.id.calendar_day_number, Integer.valueOf(i2));
            arrayList.add(textView);
        }
        setViews(arrayList, 3);
    }

    public void initView(AttributeSet attributeSet, int i2) {
        if (isInEditMode()) {
            initEditMode();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i4 - i2) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int measuredWidth = ((getMeasuredWidth() * this.mFirstViewOffset) / this.sMaxNumberOfDaysInWeek) + paddingLeft;
        int iMax = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int measuredWidth2 = getMeasuredWidth() / this.sMaxNumberOfDaysInWeek;
            if (measuredWidth + measuredWidth2 > paddingRight) {
                paddingTop += iMax;
                if (iMax > 0) {
                    paddingTop += this.mDividerSize;
                }
                measuredWidth = paddingLeft;
                iMax = 0;
            }
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                childAt.layout(marginLayoutParams.leftMargin + measuredWidth, marginLayoutParams.topMargin + paddingTop, measuredWidth + measuredWidth2, paddingTop + measuredHeight);
                iMax = Math.max(iMax, measuredHeight);
            }
            measuredWidth += measuredWidth2;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        int iMax;
        int childCount = getChildCount();
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int i5 = (this.mFirstViewOffset * size) / this.sMaxNumberOfDaysInWeek;
        int i6 = 0;
        int iCombineMeasuredStates = 0;
        int i7 = 0;
        int iMax2 = 0;
        int i8 = 0;
        while (i7 < childCount) {
            int i9 = i6;
            View childAt = getChildAt(i7);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int i10 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            int i11 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            int iMakeMeasureSpec = (size2 == Integer.MIN_VALUE || size2 == 1073741824) ? View.MeasureSpec.makeMeasureSpec(((this.sMaxNumberOfDaysInWeek * size2) / (getChildCount() + this.mFirstViewOffset)) - i11, size2) : 0;
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((size / this.sMaxNumberOfDaysInWeek) - i10, 1073741824);
            int i12 = iCombineMeasuredStates;
            int i13 = childCount;
            measureChildWithMargins(childAt, iMakeMeasureSpec2, 0, iMakeMeasureSpec, 0);
            int i14 = size / this.sMaxNumberOfDaysInWeek;
            int measuredHeight = childAt.getVisibility() != 8 ? childAt.getMeasuredHeight() + i11 : 0;
            if (size < i5 + i14) {
                i8 += iMax2;
                if (iMax2 > 0) {
                    i8 += this.mDividerSize;
                }
                iMax = Math.max(i9, i5);
                i5 = 0;
                iMax2 = 0;
            } else {
                iMax = i9;
            }
            iMax2 = Math.max(iMax2, measuredHeight);
            i5 += i14;
            iCombineMeasuredStates = childAt.getVisibility() != 8 ? View.combineMeasuredStates(i12, childAt.getMeasuredState()) : i12;
            i7++;
            i6 = iMax;
            childCount = i13;
        }
        int i15 = i6;
        int i16 = iCombineMeasuredStates;
        if (iMax2 == 0 && i8 > (i4 = this.mDividerSize)) {
            i8 -= i4;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + Math.max(i15, i5);
        int iMax3 = Math.max(getPaddingBottom() + getPaddingTop() + i8 + iMax2, getSuggestedMinimumHeight());
        int iMax4 = Math.max(paddingRight, getSuggestedMinimumWidth());
        if (mode != 1073741824) {
            size = iMax4;
        }
        if (mode2 != 1073741824) {
            size2 = iMax3;
        }
        setMeasuredDimension(View.resolveSizeAndState(size, i2, i16), View.resolveSizeAndState(size2, i3, i16 << 16));
    }

    public void setDividerSize(int i2) {
        this.mDividerSize = i2;
        requestLayout();
    }

    public void setViews(List<View> list, int i2) {
        removeAllViews();
        this.mFirstViewOffset = i2 % this.sMaxNumberOfDaysInWeek;
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            super.addView(it.next());
        }
        requestLayout();
    }
}
