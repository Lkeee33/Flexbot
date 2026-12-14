package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.viewpager.widget.ViewPager;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes27.dex */
public class PageIndicatorView extends View implements ViewPager.OnPageChangeListener {
    private float mCircleRadius;
    private float mCircleSpacing;
    private int mCurrentPage;
    private Paint mSelectedPaint;
    private Paint mUnselectedPaint;
    private ViewPager mViewPager;

    public PageIndicatorView(Context context) {
        super(context);
        initialize();
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initialize();
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        initialize();
    }

    private int getDesiredHeight() {
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return 0;
        }
        return (int) (this.mCircleRadius * 2.0f);
    }

    private int getDesiredWidth() {
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return 0;
        }
        float count = this.mViewPager.getAdapter().getCount();
        float f2 = this.mCircleRadius * 2.0f;
        float f3 = this.mCircleSpacing;
        return (int) (((f2 + f3) * count) - f3);
    }

    private int getThemeColor(Context context, @AttrRes int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.data;
    }

    private void initialize() {
        Resources resources = getContext().getResources();
        this.mCircleRadius = TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics());
        this.mCircleSpacing = TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics());
        this.mSelectedPaint = new Paint();
        this.mUnselectedPaint = new Paint();
        this.mSelectedPaint.setColor(getThemeColor(getContext(), R.attr.meridianButtonBackgroundPrimaryDefault));
        this.mUnselectedPaint.setColor(getContext().getResources().getColor(R.color.mediumgray));
    }

    private int measureDimension(int i2, int i3) {
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824 || (viewPager = this.mViewPager) == null || viewPager.getAdapter() == null) {
            return size;
        }
        return mode == Integer.MIN_VALUE ? Math.min(size, i3) : i3;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        canvas.translate((getWidth() / 2) - (getDesiredWidth() / 2), (getHeight() / 2) - (getDesiredHeight() / 2));
        int i2 = 0;
        while (i2 < this.mViewPager.getAdapter().getCount()) {
            float f2 = this.mCircleRadius;
            canvas.drawCircle(f2, f2, f2, this.mCurrentPage == i2 ? this.mSelectedPaint : this.mUnselectedPaint);
            canvas.translate((this.mCircleRadius * 2.0f) + this.mCircleSpacing, 0.0f);
            i2++;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMeasuredDimension(measureDimension(i2, getDesiredWidth()), measureDimension(i3, getDesiredHeight()));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i2, float f2, int i3) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i2) {
        this.mCurrentPage = i2;
        invalidate();
    }

    public void setPageIndicatorStyle(Integer num, Integer num2, Integer num3, Integer num4) {
        Resources resources = getContext().getResources();
        this.mCircleRadius = TypedValue.applyDimension(1, num.intValue(), resources.getDisplayMetrics());
        this.mCircleSpacing = TypedValue.applyDimension(1, num2.intValue(), resources.getDisplayMetrics());
        this.mSelectedPaint = new Paint();
        this.mUnselectedPaint = new Paint();
        this.mSelectedPaint.setColor(getContext().getResources().getColor(num3.intValue()));
        this.mUnselectedPaint.setColor(getContext().getResources().getColor(num4.intValue()));
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            viewPager2.removeOnPageChangeListener(this);
        }
        this.mViewPager = viewPager;
        this.mCurrentPage = 0;
        invalidate();
        ViewPager viewPager3 = this.mViewPager;
        if (viewPager3 != null) {
            this.mCurrentPage = viewPager3.getCurrentItem();
            this.mViewPager.addOnPageChangeListener(this);
        }
    }
}
