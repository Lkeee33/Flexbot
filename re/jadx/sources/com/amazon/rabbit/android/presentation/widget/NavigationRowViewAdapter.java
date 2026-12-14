package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class NavigationRowViewAdapter extends BaseAdapter {
    private List<Pair<String, String>> mHeaderActionPairList;
    private List<Integer> mHiddenPositions = new ArrayList();
    private LayoutInflater mInflater;

    public NavigationRowViewAdapter(Context context, List<Pair<String, String>> list) {
        this.mHeaderActionPairList = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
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

    public void appendItem(String str) {
        appendItem(str, "");
    }

    public void appendItem(String str, String str2) {
        this.mHeaderActionPairList.add(new Pair<>(str, str2));
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mHeaderActionPairList.size() - this.mHiddenPositions.size();
    }

    public List<Pair<String, String>> getHeaderActionPairList() {
        return this.mHeaderActionPairList;
    }

    @Override // android.widget.Adapter
    public Pair<String, String> getItem(int i2) {
        return this.mHeaderActionPairList.get(getAdjustedPosition(i2));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        int adjustedPosition = getAdjustedPosition(i2);
        if (view == null) {
            view = this.mInflater.inflate(R.layout.navigation_row, viewGroup, false);
            view.setTag(Integer.valueOf(adjustedPosition));
        }
        MeridianText meridianText = (MeridianText) view.findViewById(R.id.navigation_row_title);
        MeridianText meridianText2 = (MeridianText) view.findViewById(R.id.navigation_row_action);
        Pair<String, String> pair = this.mHeaderActionPairList.get(adjustedPosition);
        meridianText.setText((CharSequence) pair.first);
        meridianText2.setText(Strings.nullToEmpty((String) pair.second));
        return view;
    }

    public void hideAllButItem(int i2) {
        for (int i3 = 0; i3 < this.mHeaderActionPairList.size(); i3++) {
            hideItem(i3);
        }
        unHideItem(i2);
    }

    public void hideItem(int i2) {
        this.mHiddenPositions.add(Integer.valueOf(i2));
    }

    public void insertItem(int i2, String str) {
        this.mHeaderActionPairList.add(i2, new Pair<>(str, ""));
        notifyDataSetChanged();
    }

    public void insertItem(int i2, String str, String str2) {
        this.mHeaderActionPairList.add(i2, new Pair<>(str, str2));
        notifyDataSetChanged();
    }

    public void removeItem(int i2) {
        this.mHeaderActionPairList.remove(i2);
        notifyDataSetChanged();
    }

    public void setActionTextAtPosition(int i2, String str) {
        this.mHeaderActionPairList.set(i2, new Pair<>((String) this.mHeaderActionPairList.get(i2).first, str));
    }

    public void showAllItems() {
        this.mHiddenPositions.clear();
    }

    public void unHideItem(int i2) {
        this.mHiddenPositions.remove(i2);
    }
}
