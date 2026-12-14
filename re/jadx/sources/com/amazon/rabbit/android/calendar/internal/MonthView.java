package com.amazon.rabbit.android.calendar.internal;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import com.amazon.rabbit.android.calendar.R;
import com.amazon.rabbit.android.calendar.RabbitCalendarAdapter;
import com.amazon.rabbit.android.calendar.RabbitCalendarView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class MonthView extends DaysGridView implements View.OnClickListener, ViewRecycler.RecyclableViewGroup {
    private RabbitCalendarAdapter mAdapter;
    private Calendar mCalendar;
    private final DataSetObserver mDataSetObserver;
    private List<Pair<Integer, View>> mDayViews;
    RabbitCalendarView.OnDaySelectedCallback mOnDaySelectedCallback;
    private ViewRecycler mViewRecycler;

    public MonthView(Context context) {
        super(context);
        this.mDataSetObserver = new DataSetObserver() { // from class: com.amazon.rabbit.android.calendar.internal.MonthView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                MonthView.this.refreshView();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
            }
        };
        initView();
    }

    public MonthView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDataSetObserver = new DataSetObserver() { // from class: com.amazon.rabbit.android.calendar.internal.MonthView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                MonthView.this.refreshView();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
            }
        };
        initView();
    }

    public MonthView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mDataSetObserver = new DataSetObserver() { // from class: com.amazon.rabbit.android.calendar.internal.MonthView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                MonthView.this.refreshView();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
            }
        };
        initView();
    }

    public void initView() {
        if (isInEditMode()) {
            initEditMode();
        } else {
            this.mDayViews = new ArrayList();
            this.mCalendar = Calendar.getInstance();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RabbitCalendarView.OnDaySelectedCallback onDaySelectedCallback;
        Integer num = (Integer) view.getTag(R.id.calendar_day_number);
        if (num == null || (onDaySelectedCallback = this.mOnDaySelectedCallback) == null) {
            return;
        }
        onDaySelectedCallback.onDaySelected(this.mCalendar.get(1), this.mCalendar.get(2), num.intValue());
    }

    @Override // com.amazon.rabbit.android.calendar.internal.ViewRecycler.RecyclableViewGroup
    public void recycle() {
        List<Pair<Integer, View>> list = this.mDayViews;
        if (list != null && this.mViewRecycler != null) {
            for (Pair<Integer, View> pair : list) {
                int iIntValue = ((Integer) pair.first).intValue();
                View view = (View) pair.second;
                view.setOnClickListener(null);
                this.mViewRecycler.releaseView(iIntValue, view);
            }
            this.mDayViews = new ArrayList();
        }
        removeAllViews();
    }

    public void refreshView() {
        Calendar calendar;
        removeAllViews();
        if (this.mAdapter == null || (calendar = this.mCalendar) == null) {
            return;
        }
        int firstDayOfWeek = (((calendar.get(7) + this.sMaxNumberOfDaysInWeek) - 1) - (this.mCalendar.getFirstDayOfWeek() - 1)) % this.sMaxNumberOfDaysInWeek;
        int actualMaximum = this.mCalendar.getActualMaximum(5);
        int i2 = this.mCalendar.get(1);
        int i3 = this.mCalendar.get(2);
        ArrayList arrayList = new ArrayList();
        int i4 = 1;
        while (i4 <= actualMaximum) {
            short itemViewType = this.mAdapter.getItemViewType(i2, i3, i4);
            ViewRecycler viewRecycler = this.mViewRecycler;
            MonthView monthView = this;
            View view = this.mAdapter.getView(i2, i3, i4, viewRecycler != null ? viewRecycler.getView(itemViewType) : null, monthView);
            view.setTag(R.id.calendar_day_number, Integer.valueOf(i4));
            view.setOnClickListener(monthView);
            arrayList.add(view);
            monthView.mDayViews.add(new Pair<>(Integer.valueOf(itemViewType), view));
            i4++;
            this = monthView;
        }
        this.setViews(arrayList, firstDayOfWeek);
    }

    public void setAdapter(RabbitCalendarAdapter rabbitCalendarAdapter) {
        DataSetObserver dataSetObserver;
        RabbitCalendarAdapter rabbitCalendarAdapter2 = this.mAdapter;
        if (rabbitCalendarAdapter2 != null && (dataSetObserver = this.mDataSetObserver) != null) {
            rabbitCalendarAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.mAdapter = rabbitCalendarAdapter;
        if (rabbitCalendarAdapter != null) {
            rabbitCalendarAdapter.registerDataSetObserver(this.mDataSetObserver);
        }
        refreshView();
    }

    public void setMonth(int i2, int i3) {
        if (this.mCalendar == null) {
            this.mCalendar = Calendar.getInstance();
        }
        this.mCalendar.set(1, i2);
        this.mCalendar.set(2, i3);
        this.mCalendar.set(5, 1);
        refreshView();
    }

    public void setMonth(Calendar calendar) {
        setMonth(calendar.get(1), calendar.get(2));
    }

    public void setOnDaySelectedCallback(RabbitCalendarView.OnDaySelectedCallback onDaySelectedCallback) {
        this.mOnDaySelectedCallback = onDaySelectedCallback;
    }

    public void setViewRecycler(ViewRecycler viewRecycler) {
        this.mViewRecycler = viewRecycler;
    }
}
