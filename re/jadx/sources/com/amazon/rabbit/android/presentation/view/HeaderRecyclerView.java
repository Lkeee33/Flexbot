package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes27.dex */
public class HeaderRecyclerView extends RecyclerView {
    private View mHeader;
    private HeaderRecyclerAdapter mHeaderRecyclerAdapter;

    public class HeaderSpanSizeLookup extends GridLayoutManager.SpanSizeLookup {
        private final GridLayoutManager mLayoutManager;
        private final GridLayoutManager.SpanSizeLookup mPreviousSpanSizeLookup;

        public HeaderSpanSizeLookup(GridLayoutManager gridLayoutManager) {
            this.mLayoutManager = gridLayoutManager;
            this.mPreviousSpanSizeLookup = gridLayoutManager.getSpanSizeLookup();
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i2) {
            if (HeaderRecyclerView.this.mHeaderRecyclerAdapter != null && HeaderRecyclerView.this.mHeaderRecyclerAdapter.isHeader(i2)) {
                return this.mLayoutManager.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.mPreviousSpanSizeLookup;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i2);
            }
            return 1;
        }
    }

    public HeaderRecyclerView(Context context) {
        super(context);
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public RecyclerView.Adapter getAdapter() {
        HeaderRecyclerAdapter headerRecyclerAdapter = this.mHeaderRecyclerAdapter;
        if (headerRecyclerAdapter == null) {
            return null;
        }
        return headerRecyclerAdapter.getBaseAdapter();
    }

    public View getHeader() {
        return this.mHeader;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            HeaderRecyclerAdapter headerRecyclerAdapter = new HeaderRecyclerAdapter(adapter);
            this.mHeaderRecyclerAdapter = headerRecyclerAdapter;
            headerRecyclerAdapter.setHeader(this.mHeader);
        } else {
            this.mHeaderRecyclerAdapter = null;
        }
        super.setAdapter(this.mHeaderRecyclerAdapter);
    }

    public void setHeader(View view) {
        this.mHeader = view;
        HeaderRecyclerAdapter headerRecyclerAdapter = this.mHeaderRecyclerAdapter;
        if (headerRecyclerAdapter != null) {
            headerRecyclerAdapter.setHeader(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new HeaderSpanSizeLookup(gridLayoutManager));
        }
        super.setLayoutManager(layoutManager);
    }
}
