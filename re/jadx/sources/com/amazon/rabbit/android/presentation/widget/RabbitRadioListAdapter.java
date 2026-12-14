package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.amazon.rabbit.android.log.RLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class RabbitRadioListAdapter extends BaseAdapter {
    private List<Integer> mHiddenPositions = new ArrayList();
    private LayoutInflater mInflater;
    private List<RabbitRadioListItem> mRabbitRadioListItems;

    public RabbitRadioListAdapter(Context context, List<RabbitRadioListItem> list) {
        this.mRabbitRadioListItems = list;
        this.mInflater = LayoutInflater.from(context);
    }

    private int getAdjustedPosition(int i2) {
        Iterator<Integer> it = this.mHiddenPositions.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() <= i2) {
                i2++;
            }
        }
        return i2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mRabbitRadioListItems.size() - this.mHiddenPositions.size();
    }

    @Override // android.widget.Adapter
    public RabbitRadioListItem getItem(int i2) {
        return this.mRabbitRadioListItems.get(getAdjustedPosition(i2));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        int adjustedPosition = getAdjustedPosition(i2);
        RabbitRadioListItem rabbitRadioListItem = this.mRabbitRadioListItems.get(adjustedPosition);
        if (view == null) {
            view = this.mInflater.inflate(rabbitRadioListItem.getLayout(), viewGroup, false);
            view.setTag(Integer.valueOf(adjustedPosition));
        }
        if (view instanceof RabbitRadioListItemView) {
            ((RabbitRadioListItemView) view).setupView(rabbitRadioListItem);
            return view;
        }
        RLog.e(RabbitRadioListAdapter.class.getName(), "View is not an instance of RabbitRadioListItemView");
        return view;
    }

    public void hideAllButItem(int i2) {
        for (int i3 = 0; i3 < this.mRabbitRadioListItems.size(); i3++) {
            hideItem(i3);
        }
        unHideItem(i2);
    }

    public void hideItem(int i2) {
        this.mHiddenPositions.add(Integer.valueOf(i2));
    }

    public void showAllItems() {
        this.mHiddenPositions.clear();
    }

    public void unHideItem(int i2) {
        this.mHiddenPositions.remove(i2);
    }
}
