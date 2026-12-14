package com.amazon.rabbit.android.presentation.itinerary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow;
import com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRowType;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class SimpleItineraryListAdapter extends BaseAdapter {
    private final LayoutInflater mLayoutInflater;
    private final List<ItineraryRow> mRows = Lists.newArrayList();

    public SimpleItineraryListAdapter(Context context) {
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mRows.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return getRow(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i2) {
        return this.mRows.get(i2).getViewType();
    }

    public ItineraryRow getRow(int i2) {
        return this.mRows.get(i2);
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        return this.mRows.get(i2).getView(this.mLayoutInflater, view, viewGroup);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItineraryRowType.values().length;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public abstract boolean isEnabled(int i2);

    public void setData(List<ItineraryRow> list) {
        this.mRows.clear();
        this.mRows.addAll(list);
        notifyDataSetChanged();
    }
}
