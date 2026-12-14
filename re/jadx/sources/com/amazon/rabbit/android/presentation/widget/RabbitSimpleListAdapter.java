package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.amazon.rabbit.R;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class RabbitSimpleListAdapter extends BaseAdapter {
    private List<String> mData;
    private LayoutInflater mInflater;

    public RabbitSimpleListAdapter(Context context, List<String> list) {
        this.mData = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mData.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return this.mData.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.mInflater.inflate(R.layout.layout_simple_list_item, (ViewGroup) null);
        }
        ((TextView) view.findViewById(R.id.rabbit_simple_text_view)).setText(this.mData.get(i2));
        return view;
    }
}
