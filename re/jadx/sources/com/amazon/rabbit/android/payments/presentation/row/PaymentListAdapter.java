package com.amazon.rabbit.android.payments.presentation.row;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class PaymentListAdapter extends BaseAdapter {
    private final LayoutInflater mLayoutInflater;
    private final List<PaymentRow> mRows = Lists.newArrayList();

    public PaymentListAdapter(Context context) {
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

    public PaymentRow getRow(int i2) {
        return this.mRows.get(i2);
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        return this.mRows.get(i2).getView(this.mLayoutInflater, view, viewGroup);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return PaymentRowType.values().length;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public abstract boolean isEnabled(int i2);

    public void setData(List<PaymentRow> list) {
        this.mRows.clear();
        this.mRows.addAll(list);
        notifyDataSetChanged();
    }
}
