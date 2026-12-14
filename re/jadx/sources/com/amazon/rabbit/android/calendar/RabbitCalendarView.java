package com.amazon.rabbit.android.calendar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.amazon.rabbit.android.calendar.internal.CalendarViewPager;
import com.amazon.rabbit.android.calendar.internal.DaysHeaderView;
import com.amazon.rabbit.android.calendar.internal.HeaderView;
import com.amazon.rabbit.android.calendar.internal.MonthPagerAdapter;
import com.amazon.rabbit.android.calendar.internal.MonthView;
import com.amazon.rabbit.android.calendar.internal.model.CalendarDefinition;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes28.dex */
public class RabbitCalendarView extends LinearLayout {
    private CalendarDefinition mCal;
    private int mDaysGridDividerSize;
    private int mDaysHeaderTextAppearance;
    private int mDaysHeaderViewMarginBottom;
    private HeaderView mHeaderView;
    private int mHeaderViewMarginBottom;
    private int mHeaderViewMonthNameTextViewStyle;
    private int mHeaderViewNextButtonDrawableRes;
    private int mHeaderViewPrevButtonDrawableRes;
    private MonthPagerAdapter mMonthPagerAdapter;
    private final HeaderView.NavigationListenerCallback mNavigationListenerCallback;
    private int mOverScrollMode;
    private CalendarViewPager mViewPager;
    private final ViewPager.OnPageChangeListener mViewPagerListener;

    public interface OnDaySelectedCallback {
        void onDaySelected(int i2, int i3, int i4);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.amazon.rabbit.android.calendar.RabbitCalendarView.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        };
        int endMonth;
        int endYear;
        int selectedMonth;
        int selectedYear;
        int startMonth;
        int startYear;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.selectedYear = parcel.readInt();
            this.selectedMonth = parcel.readInt();
            this.startYear = parcel.readInt();
            this.startMonth = parcel.readInt();
            this.endYear = parcel.readInt();
            this.endMonth = parcel.readInt();
        }

        public /* synthetic */ SavedState(Parcel parcel, int i2) {
            this(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.selectedYear);
            parcel.writeInt(this.selectedMonth);
            parcel.writeInt(this.startYear);
            parcel.writeInt(this.startMonth);
            parcel.writeInt(this.endYear);
            parcel.writeInt(this.endMonth);
        }
    }

    public RabbitCalendarView(Context context) {
        super(context);
        this.mNavigationListenerCallback = new HeaderView.NavigationListenerCallback() { // from class: com.amazon.rabbit.android.calendar.RabbitCalendarView.1
            @Override // com.amazon.rabbit.android.calendar.internal.HeaderView.NavigationListenerCallback
            public void onNextMonthSelected(HeaderView headerView) {
                RabbitCalendarView.this.switchCurrentMonth(1);
            }

            @Override // com.amazon.rabbit.android.calendar.internal.HeaderView.NavigationListenerCallback
            public void onPrevMonthSelected(HeaderView headerView) {
                RabbitCalendarView.this.switchCurrentMonth(-1);
            }
        };
        this.mViewPagerListener = new ViewPager.OnPageChangeListener() { // from class: com.amazon.rabbit.android.calendar.RabbitCalendarView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f2, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                RabbitCalendarView rabbitCalendarView = RabbitCalendarView.this;
                rabbitCalendarView.setCurrentMonthHeader(rabbitCalendarView.mMonthPagerAdapter.getCalendarForPosition(i2));
            }
        };
        initView(null, 0);
    }

    public RabbitCalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mNavigationListenerCallback = new HeaderView.NavigationListenerCallback() { // from class: com.amazon.rabbit.android.calendar.RabbitCalendarView.1
            @Override // com.amazon.rabbit.android.calendar.internal.HeaderView.NavigationListenerCallback
            public void onNextMonthSelected(HeaderView headerView) {
                RabbitCalendarView.this.switchCurrentMonth(1);
            }

            @Override // com.amazon.rabbit.android.calendar.internal.HeaderView.NavigationListenerCallback
            public void onPrevMonthSelected(HeaderView headerView) {
                RabbitCalendarView.this.switchCurrentMonth(-1);
            }
        };
        this.mViewPagerListener = new ViewPager.OnPageChangeListener() { // from class: com.amazon.rabbit.android.calendar.RabbitCalendarView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f2, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                RabbitCalendarView rabbitCalendarView = RabbitCalendarView.this;
                rabbitCalendarView.setCurrentMonthHeader(rabbitCalendarView.mMonthPagerAdapter.getCalendarForPosition(i2));
            }
        };
        initView(attributeSet, 0);
    }

    public RabbitCalendarView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mNavigationListenerCallback = new HeaderView.NavigationListenerCallback() { // from class: com.amazon.rabbit.android.calendar.RabbitCalendarView.1
            @Override // com.amazon.rabbit.android.calendar.internal.HeaderView.NavigationListenerCallback
            public void onNextMonthSelected(HeaderView headerView) {
                RabbitCalendarView.this.switchCurrentMonth(1);
            }

            @Override // com.amazon.rabbit.android.calendar.internal.HeaderView.NavigationListenerCallback
            public void onPrevMonthSelected(HeaderView headerView) {
                RabbitCalendarView.this.switchCurrentMonth(-1);
            }
        };
        this.mViewPagerListener = new ViewPager.OnPageChangeListener() { // from class: com.amazon.rabbit.android.calendar.RabbitCalendarView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i3, float f2, int i4) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i3) {
                RabbitCalendarView rabbitCalendarView = RabbitCalendarView.this;
                rabbitCalendarView.setCurrentMonthHeader(rabbitCalendarView.mMonthPagerAdapter.getCalendarForPosition(i3));
            }
        };
        initView(attributeSet, i2);
    }

    private void initEditMode(AttributeSet attributeSet, int i2) {
        addView(new HeaderView(getContext(), attributeSet, i2));
        addView(new DaysHeaderView(getContext(), attributeSet, i2));
        addView(new MonthView(getContext(), attributeSet, i2));
    }

    private void initView(AttributeSet attributeSet, int i2) {
        setOrientation(1);
        setAttrs(attributeSet, i2);
        if (isInEditMode()) {
            initEditMode(attributeSet, i2);
            return;
        }
        this.mCal = new CalendarDefinition(1);
        HeaderView headerView = new HeaderView(getContext());
        this.mHeaderView = headerView;
        headerView.setCalendar(this.mCal);
        this.mHeaderView.setNavigationListenerCallback(this.mNavigationListenerCallback);
        this.mHeaderView.setNextButtonDrawableRes(this.mHeaderViewNextButtonDrawableRes);
        this.mHeaderView.setPrevButtonDrawableRes(this.mHeaderViewPrevButtonDrawableRes);
        this.mHeaderView.setTextAppearance(this.mHeaderViewMonthNameTextViewStyle);
        MonthPagerAdapter monthPagerAdapter = new MonthPagerAdapter(this.mCal);
        this.mMonthPagerAdapter = monthPagerAdapter;
        monthPagerAdapter.setDaysHeaderViewMarginBottom(this.mDaysHeaderViewMarginBottom);
        this.mMonthPagerAdapter.setDaysHeaderTextAppearance(this.mDaysHeaderTextAppearance);
        this.mMonthPagerAdapter.setDaysGridDividerSize(this.mDaysGridDividerSize);
        CalendarViewPager calendarViewPager = new CalendarViewPager(getContext());
        this.mViewPager = calendarViewPager;
        calendarViewPager.setAdapter(this.mMonthPagerAdapter);
        this.mViewPager.setOnPageChangeListener(this.mViewPagerListener);
        this.mViewPager.setCurrentItem(this.mMonthPagerAdapter.getPosition(this.mCal.getCalendar()), false);
        this.mViewPager.setOverScrollMode(this.mOverScrollMode);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, this.mHeaderViewMarginBottom);
        addView(this.mHeaderView, layoutParams);
        addView(this.mViewPager, new LinearLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentMonthHeader(Calendar calendar) {
        this.mCal.setMonth(calendar);
        this.mHeaderView.setMonth(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchCurrentMonth(int i2) {
        Calendar calendar = this.mCal.getCalendar();
        calendar.add(2, i2);
        int position = this.mMonthPagerAdapter.getPosition(calendar);
        if (position >= 0) {
            this.mViewPager.setCurrentItem(position, true);
        }
    }

    private void updateCalendarDefinition() {
        this.mHeaderView.setCalendar(this.mCal);
        this.mMonthPagerAdapter.setCalendarDefinition(this.mCal);
        int position = this.mMonthPagerAdapter.getPosition(this.mCal.getCalendar());
        if (position >= 0) {
            this.mViewPager.setCurrentItem(position, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        super.dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        super.dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mCal.setStartMonth(savedState.startYear, savedState.startMonth);
        this.mCal.setEndMonth(savedState.endYear, savedState.endMonth);
        this.mCal.setMonth(savedState.selectedYear, savedState.selectedMonth);
        this.mHeaderView.setCalendar(this.mCal);
        this.mMonthPagerAdapter.setCalendarDefinition(this.mCal);
        this.mViewPager.setCurrentItem(this.mMonthPagerAdapter.getPosition(this.mCal.getCalendar()), false);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.startYear = this.mCal.getStartCalendar().get(1);
        savedState.startMonth = this.mCal.getStartCalendar().get(2);
        savedState.endYear = this.mCal.getEndCalendar().get(1);
        savedState.endMonth = this.mCal.getEndCalendar().get(2);
        savedState.selectedYear = this.mCal.getCalendar().get(1);
        savedState.selectedMonth = this.mCal.getCalendar().get(2);
        return savedState;
    }

    public void setAdapter(RabbitCalendarAdapter rabbitCalendarAdapter) {
        this.mMonthPagerAdapter.setAdapter(rabbitCalendarAdapter);
    }

    public void setAttrs(AttributeSet attributeSet, int i2) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.RabbitCalendarView, i2, R.style.DefaultRabbitCalendarViewStyle);
            this.mHeaderViewMarginBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RabbitCalendarView_headerMarginBottom, 0);
            this.mHeaderViewMonthNameTextViewStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RabbitCalendarView_headerTextViewStyle, R.style.DefaultHeaderTextViewStyle);
            this.mHeaderViewPrevButtonDrawableRes = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RabbitCalendarView_headerLeftArrowDrawable, R.drawable.left_arrow);
            this.mHeaderViewNextButtonDrawableRes = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RabbitCalendarView_headerRightArrowDrawable, R.drawable.right_arrow);
            this.mDaysHeaderTextAppearance = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RabbitCalendarView_daysHeaderTextViewStyle, R.style.DefaultDaysHeaderTextViewStyle);
            this.mDaysHeaderViewMarginBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RabbitCalendarView_daysHeaderMarginBottom, 0);
            this.mDaysGridDividerSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RabbitCalendarView_daysGridRowDividerSize, 0);
            this.mOverScrollMode = typedArrayObtainStyledAttributes.getInt(R.styleable.RabbitCalendarView_android_overScrollMode, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setCalendarEndDate(int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i2, i3, 1);
        calendar.add(2, 1);
        this.mCal.setEndCalendar(calendar);
        updateCalendarDefinition();
    }

    public void setCalendarEndDate(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(2, 1);
        this.mCal.setEndCalendar(calendar);
        updateCalendarDefinition();
    }

    public void setCalendarStartDate(int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i2, i3, 1);
        this.mCal.setStartCalendar(calendar);
        updateCalendarDefinition();
    }

    public void setCalendarStartDate(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        this.mCal.setStartCalendar(calendar);
        updateCalendarDefinition();
    }

    public void setCurrentMonth(int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i2, i3, 1);
        this.mViewPager.setCurrentItem(this.mMonthPagerAdapter.getPosition(calendar), false);
        setCurrentMonthHeader(this.mCal.getCalendar());
    }

    public void setDaysHeaderTypeface(Typeface typeface) {
        this.mMonthPagerAdapter.setDaysHeaderTypeface(typeface);
    }

    public void setMonthHeaderTypeface(Typeface typeface) {
        this.mHeaderView.setTypeface(typeface);
    }

    public void setOnDaySelectedCallback(OnDaySelectedCallback onDaySelectedCallback) {
        this.mMonthPagerAdapter.setOnDaySelectedCallback(onDaySelectedCallback);
    }

    public void setTypeface(Typeface typeface) {
        this.mHeaderView.setTypeface(typeface);
        this.mMonthPagerAdapter.setDaysHeaderTypeface(typeface);
    }
}
