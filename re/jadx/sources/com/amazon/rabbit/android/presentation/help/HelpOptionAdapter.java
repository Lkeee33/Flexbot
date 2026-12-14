package com.amazon.rabbit.android.presentation.help;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class HelpOptionAdapter extends BaseAdapter {
    private final Context mContext;
    private List<HelpOption> mOptions;

    public HelpOptionAdapter(Context context) {
        this(context, Collections.EMPTY_LIST);
    }

    public HelpOptionAdapter(Context context, List<HelpOption> list) {
        this.mContext = context;
        this.mOptions = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mOptions.size();
    }

    public HelpOption getHelpOption(int i2) {
        return this.mOptions.get(i2);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return getHelpOption(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(R.layout.help_option, viewGroup, false);
        }
        HelpOption helpOption = getHelpOption(i2);
        ((MeridianText) view).setText(helpOption.getTitle());
        view.setOnClickListener(helpOption.onClickListener);
        return view;
    }

    public void setOptions(List<HelpOption> list) {
        this.mOptions = list;
        notifyDataSetChanged();
    }
}
