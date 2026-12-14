package com.amazon.rabbit.android.presentation.itinerary.row;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractSummaryRow implements ItineraryRow {

    public static class ViewHolder {
        public ViewHolder(View view) {
        }
    }

    public abstract void bindData(ViewHolder viewHolder);

    public ViewHolder createViewHolder(View view) {
        return new ViewHolder(view);
    }

    public abstract int getLayoutId();

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        ViewHolder viewHolderCreateViewHolder;
        if (view == null) {
            view = layoutInflater.inflate(getLayoutId(), viewGroup, false);
            viewHolderCreateViewHolder = createViewHolder(view);
            view.setTag(viewHolderCreateViewHolder);
        } else {
            viewHolderCreateViewHolder = (ViewHolder) view.getTag();
        }
        bindData(viewHolderCreateViewHolder);
        return view;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public abstract int getViewType();
}
