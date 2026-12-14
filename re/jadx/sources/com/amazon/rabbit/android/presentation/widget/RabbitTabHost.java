package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes27.dex */
public class RabbitTabHost extends LinearLayout {
    public static final OnTabSelectedListener DUMMY_TAB_SELECTED_LISTENER = new OnTabSelectedListener() { // from class: com.amazon.rabbit.android.presentation.widget.RabbitTabHost.1
        @Override // com.amazon.rabbit.android.presentation.widget.RabbitTabHost.OnTabSelectedListener
        public void onTabSelected(RabbitTabHost rabbitTabHost, View view, int i2) {
        }
    };
    private Button lastSelectedButton;
    private RabbitTabHostAdapter mAdapter;
    private DataSetObserver mDataSetObserver;
    private View.OnClickListener mOnTabClickListener;
    private OnTabSelectedListener mOnTabSelectedListener;
    private int mSelectedPosition;

    public class OnTabClickListener implements View.OnClickListener {
        private OnTabClickListener() {
        }

        public /* synthetic */ OnTabClickListener(RabbitTabHost rabbitTabHost, int i2) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Integer num = (Integer) view.getTag();
            if (num == null || num.intValue() == RabbitTabHost.this.mSelectedPosition) {
                return;
            }
            RabbitTabHost.this.mOnTabSelectedListener.onTabSelected(RabbitTabHost.this, view, num.intValue());
            RabbitTabHost.this.mSelectedPosition = num.intValue();
        }
    }

    public interface OnTabSelectedListener {
        void onTabSelected(RabbitTabHost rabbitTabHost, View view, int i2);
    }

    public class TabDataSetObserver extends DataSetObserver {
        private TabDataSetObserver() {
        }

        public /* synthetic */ TabDataSetObserver(RabbitTabHost rabbitTabHost, int i2) {
            this();
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            RabbitTabHost.this.refreshView();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public RabbitTabHost(Context context) {
        super(context);
        this.mAdapter = null;
        int i2 = 0;
        this.mDataSetObserver = new TabDataSetObserver(this, i2);
        this.mOnTabSelectedListener = DUMMY_TAB_SELECTED_LISTENER;
        this.mOnTabClickListener = new OnTabClickListener(this, i2);
        this.mSelectedPosition = 0;
        this.lastSelectedButton = null;
    }

    public RabbitTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAdapter = null;
        int i2 = 0;
        this.mDataSetObserver = new TabDataSetObserver(this, i2);
        this.mOnTabSelectedListener = DUMMY_TAB_SELECTED_LISTENER;
        this.mOnTabClickListener = new OnTabClickListener(this, i2);
        this.mSelectedPosition = 0;
        this.lastSelectedButton = null;
    }

    public int getSelectedPosition() {
        return this.mSelectedPosition;
    }

    public final boolean hasOnTabSelectedListener() {
        return !this.mOnTabSelectedListener.equals(DUMMY_TAB_SELECTED_LISTENER);
    }

    public void refreshView() {
        if (this.mAdapter == null) {
            return;
        }
        removeAllViews();
        for (int i2 = 0; i2 < this.mAdapter.getCount(); i2++) {
            View view = this.mAdapter.getView(i2, null, this);
            ((Button) view.findViewById(R.id.rabbit_tab_button)).setOnClickListener(this.mOnTabClickListener);
            addView(view);
        }
        setSelected(this.mSelectedPosition);
    }

    public void setAdapter(RabbitTabHostAdapter rabbitTabHostAdapter) {
        DataSetObserver dataSetObserver;
        RabbitTabHostAdapter rabbitTabHostAdapter2 = this.mAdapter;
        if (rabbitTabHostAdapter2 != null && (dataSetObserver = this.mDataSetObserver) != null) {
            rabbitTabHostAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        if (rabbitTabHostAdapter != null) {
            this.mAdapter = rabbitTabHostAdapter;
            rabbitTabHostAdapter.registerDataSetObserver(this.mDataSetObserver);
            setSelected(this.mSelectedPosition);
            refreshView();
        }
    }

    public void setOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        this.mOnTabSelectedListener = onTabSelectedListener;
    }

    public void setSelected(int i2) {
        Button button;
        if (getChildCount() == 0 || i2 < 0 || i2 >= getChildCount() || (button = (Button) getChildAt(i2).findViewById(R.id.rabbit_tab_button)) == null) {
            return;
        }
        button.setSelected(true);
        this.mSelectedPosition = i2;
        Button button2 = this.lastSelectedButton;
        if (button2 != null) {
            button2.setSelected(false);
        }
        this.lastSelectedButton = button;
    }
}
