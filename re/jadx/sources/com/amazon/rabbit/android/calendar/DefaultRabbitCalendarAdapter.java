package com.amazon.rabbit.android.calendar;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: loaded from: classes28.dex */
public class DefaultRabbitCalendarAdapter extends RabbitCalendarAdapter {
    private SparseArray<String> mDayTextSparseArray;

    public DefaultRabbitCalendarAdapter(Context context) {
        super(context);
        this.mDayTextSparseArray = new SparseArray<>();
        for (int i2 = 1; i2 <= 31; i2++) {
            this.mDayTextSparseArray.put(i2, String.format(Locale.getDefault(), "%n%1$d%n", Integer.valueOf(i2)));
        }
    }

    @Override // com.amazon.rabbit.android.calendar.RabbitCalendarAdapter
    public short getItemViewType(int i2, int i3, int i4) {
        return (short) 0;
    }

    @Override // com.amazon.rabbit.android.calendar.RabbitCalendarAdapter
    public View getView(int i2, int i3, int i4, View view, ViewGroup viewGroup) {
        TextView textView = (view == null || !(view instanceof TextView)) ? new TextView(getContext()) : (TextView) view;
        textView.setGravity(17);
        textView.setText(this.mDayTextSparseArray.get(i4));
        return textView;
    }

    @Override // com.amazon.rabbit.android.calendar.RabbitCalendarAdapter
    public short getViewTypeCount() {
        return (short) 1;
    }
}
