package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.rabbit.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes27.dex */
public class CheckBoxListAdapter extends BaseAdapter {
    private final Set<Integer> mCheckedIndices;
    private final LayoutInflater mLayoutInflater;
    private final OnCheckBoxListSelectionChangedListener mListener;
    private final List<String> mOptions;

    public interface OnCheckBoxListSelectionChangedListener {
        void onCheckBoxListSelectionChanged(CheckBoxListAdapter checkBoxListAdapter);
    }

    public static class ViewHolder {
        MeridianCheckbox checkBox;

        public ViewHolder(View view) {
            this.checkBox = (MeridianCheckbox) view.findViewById(R.id.checkbox_row_checkbox);
        }
    }

    public CheckBoxListAdapter(Context context, List<String> list, OnCheckBoxListSelectionChangedListener onCheckBoxListSelectionChangedListener) {
        this(context, list, Collections.EMPTY_SET, onCheckBoxListSelectionChangedListener);
    }

    public CheckBoxListAdapter(Context context, List<String> list, Set<Integer> set, OnCheckBoxListSelectionChangedListener onCheckBoxListSelectionChangedListener) {
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mOptions = new ArrayList(list);
        this.mCheckedIndices = new HashSet(set);
        this.mListener = onCheckBoxListSelectionChangedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getView$0(int i2, ViewHolder viewHolder, View view) {
        boolean zIsChecked = isChecked(i2);
        viewHolder.checkBox.setChecked(!zIsChecked);
        setChecked(i2, !zIsChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getView$1(int i2, MeridianCheckbox meridianCheckbox, boolean z2) {
        if (isChecked(i2) != z2) {
            setChecked(i2, z2);
        }
    }

    public Set<String> getCheckedOptions() {
        HashSet hashSet = new HashSet();
        Iterator<Integer> it = this.mCheckedIndices.iterator();
        while (it.hasNext()) {
            hashSet.add(getItem(it.next().intValue()));
        }
        return hashSet;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mOptions.size();
    }

    @Override // android.widget.Adapter
    public String getItem(int i2) {
        return this.mOptions.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(final int i2, View view, ViewGroup viewGroup) {
        final ViewHolder viewHolder;
        if (view != null) {
            viewHolder = (ViewHolder) view.getTag();
        } else {
            view = this.mLayoutInflater.inflate(R.layout.checkbox_list_row, viewGroup, false);
            viewHolder = new ViewHolder(view);
            view.setTag(viewHolder);
        }
        viewHolder.checkBox.setText(this.mOptions.get(i2));
        viewHolder.checkBox.setChecked(isChecked(i2));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.widget.CheckBoxListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$getView$0(i2, viewHolder, view2);
            }
        });
        viewHolder.checkBox.setOnCheckedChangeListener(new MeridianCheckbox.OnCheckedChangeListener() { // from class: com.amazon.rabbit.android.presentation.widget.CheckBoxListAdapter$$ExternalSyntheticLambda1
            @Override // com.amazon.meridian.checkbox.MeridianCheckbox.OnCheckedChangeListener
            public final void onCheckedChanged(MeridianCheckbox meridianCheckbox, boolean z2) {
                this.f$0.lambda$getView$1(i2, meridianCheckbox, z2);
            }
        });
        return view;
    }

    public boolean isChecked(int i2) {
        if (i2 < 0 || i2 >= this.mOptions.size()) {
            throw new IndexOutOfBoundsException(String.format("No item at index %d (size: %d)", Integer.valueOf(i2), Integer.valueOf(this.mOptions.size())));
        }
        return this.mCheckedIndices.contains(Integer.valueOf(i2));
    }

    public void setChecked(int i2, boolean z2) {
        if (i2 < 0 || i2 >= this.mOptions.size()) {
            throw new IndexOutOfBoundsException(String.format("No item at index %d (size: %d)", Integer.valueOf(i2), Integer.valueOf(this.mOptions.size())));
        }
        if (z2) {
            this.mCheckedIndices.add(Integer.valueOf(i2));
        } else {
            this.mCheckedIndices.remove(Integer.valueOf(i2));
        }
        OnCheckBoxListSelectionChangedListener onCheckBoxListSelectionChangedListener = this.mListener;
        if (onCheckBoxListSelectionChangedListener != null) {
            onCheckBoxListSelectionChangedListener.onCheckBoxListSelectionChanged(this);
        }
    }

    public void setOptions(List<String> list) {
        this.mOptions.clear();
        this.mOptions.addAll(list);
        this.mCheckedIndices.clear();
        notifyDataSetChanged();
        OnCheckBoxListSelectionChangedListener onCheckBoxListSelectionChangedListener = this.mListener;
        if (onCheckBoxListSelectionChangedListener != null) {
            onCheckBoxListSelectionChangedListener.onCheckBoxListSelectionChanged(this);
        }
    }
}
