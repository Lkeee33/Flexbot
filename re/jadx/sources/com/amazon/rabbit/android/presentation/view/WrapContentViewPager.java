package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes27.dex */
public class WrapContentViewPager extends ViewPager {
    private static final String TAG = "WrapContentViewPager";
    private boolean safeTouchEnabled;

    public WrapContentViewPager(Context context) {
        super(context);
        this.safeTouchEnabled = false;
    }

    public WrapContentViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.safeTouchEnabled = false;
    }

    public int getMaxHeightOfChildren(int i2) {
        int iMax = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            childAt.measure(i2, View.MeasureSpec.makeMeasureSpec(0, 0));
            iMax = Math.max(iMax, childAt.getMeasuredHeight());
        }
        return iMax;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.safeTouchEnabled) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IndexOutOfBoundsException e2) {
            Log.w(TAG, "IndexOutOfBoundsException in onInterceptTouchEvent: " + e2.getMessage());
            return false;
        } catch (NullPointerException e3) {
            Log.w(TAG, "NullPointerException in onInterceptTouchEvent: " + e3.getMessage());
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getMaxHeightOfChildren(i2), 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.safeTouchEnabled) {
            return super.onTouchEvent(motionEvent);
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IndexOutOfBoundsException e2) {
            Log.w(TAG, "IndexOutOfBoundsException in onTouchEvent: " + e2.getMessage());
            return false;
        } catch (NullPointerException e3) {
            Log.w(TAG, "NullPointerException in onTouchEvent: " + e3.getMessage());
            return false;
        }
    }

    public void setSafeTouchEnabled(boolean z2) {
        this.safeTouchEnabled = z2;
    }
}
