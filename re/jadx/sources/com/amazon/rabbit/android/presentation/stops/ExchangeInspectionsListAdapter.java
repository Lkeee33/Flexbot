package com.amazon.rabbit.android.presentation.stops;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.amazon.rabbit.R;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ExchangeInspectionsListAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private List<String> mInspectionInstructions;

    public ExchangeInspectionsListAdapter(Context context, List<String> list) {
        this.mInspectionInstructions = list;
        this.mInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mInspectionInstructions.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return this.mInspectionInstructions.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.mInflater.inflate(R.layout.exchange_item_verify_instruction_row, viewGroup, false);
        }
        ((TextView) view.findViewById(R.id.inspection_instruction_index)).setText(R.string.exchange_verify_instruction_index);
        ((TextView) view.findViewById(R.id.inspection_instruction_value)).setText(this.mInspectionInstructions.get(i2));
        return view;
    }
}
