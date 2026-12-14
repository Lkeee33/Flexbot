package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.amazon.rabbit.android.presentation.alert.dialog.OptionsInfo;
import com.amazon.rabbit.android.shared.view.OptionStatus;

/* JADX INFO: loaded from: classes27.dex */
public class OptionsList extends LinearLayout {
    private View.OnClickListener mClickListener;
    private OnMenuItemSelectedListener mItemSelectedListener;
    private OptionsListAdapter mListAdapter;
    private OptionsListObserver mOptionsListObserver;

    public class OnItemClickListener implements View.OnClickListener {
        private OnItemClickListener() {
        }

        public /* synthetic */ OnItemClickListener(OptionsList optionsList, int i2) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OptionsInfo item = OptionsList.this.mListAdapter.getItem(OptionsList.this.indexOfChild(view));
            OptionsList.this.mItemSelectedListener.onItemSelected(OptionsList.this, view, item.tag, item.status != OptionStatus.DISABLED);
        }
    }

    public interface OnMenuItemSelectedListener {
        void onItemSelected(OptionsList optionsList, View view, String str, boolean z2);
    }

    public class OptionsListObserver extends DataSetObserver {
        private OptionsListObserver() {
        }

        public /* synthetic */ OptionsListObserver(OptionsList optionsList, int i2) {
            this();
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            OptionsList.this.refreshView();
        }
    }

    public OptionsList(Context context) {
        super(context);
        int i2 = 0;
        this.mOptionsListObserver = new OptionsListObserver(this, i2);
        this.mClickListener = new OnItemClickListener(this, i2);
    }

    public OptionsList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i2 = 0;
        this.mOptionsListObserver = new OptionsListObserver(this, i2);
        this.mClickListener = new OnItemClickListener(this, i2);
    }

    public void refreshView() {
        if (this.mListAdapter == null) {
            return;
        }
        removeAllViews();
        for (int i2 = 0; i2 < this.mListAdapter.getCount(); i2++) {
            View view = this.mListAdapter.getView(i2, null, this);
            view.setOnClickListener(this.mClickListener);
            addView(view);
        }
    }

    public void setAdapter(OptionsListAdapter optionsListAdapter) {
        if (optionsListAdapter != null) {
            this.mListAdapter = optionsListAdapter;
            optionsListAdapter.registerDataSetObserver(this.mOptionsListObserver);
            refreshView();
        }
    }

    public void setItemSelectedListener(OnMenuItemSelectedListener onMenuItemSelectedListener) {
        this.mItemSelectedListener = onMenuItemSelectedListener;
    }
}
