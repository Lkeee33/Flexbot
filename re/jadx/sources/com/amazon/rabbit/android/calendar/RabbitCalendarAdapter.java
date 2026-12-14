package com.amazon.rabbit.android.calendar;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public abstract class RabbitCalendarAdapter {
    private Context mContext;
    private List<DataSetObserver> mDataSetObservers = new ArrayList();

    public RabbitCalendarAdapter(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    public abstract short getItemViewType(int i2, int i3, int i4);

    public abstract View getView(int i2, int i3, int i4, View view, ViewGroup viewGroup);

    public abstract short getViewTypeCount();

    public void notifyDataSetChanged() {
        Iterator<DataSetObserver> it = this.mDataSetObservers.iterator();
        while (it.hasNext()) {
            it.next().onChanged();
        }
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.mDataSetObservers.add(dataSetObserver);
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.mDataSetObservers.remove(dataSetObserver);
    }
}
