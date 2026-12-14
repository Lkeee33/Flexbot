package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.presentation.stops.ExchangeInspectionsListAdapter;
import com.amazon.rabbit.databinding.ExchangeInspectionViewBinding;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class ExchangeInspectionView extends LinearLayout {
    ExchangeInspectionViewBinding binding;
    private ExchangeInspectionsListAdapter mAdapter;
    LinearLayout mExchangeInspectionLayout;
    ListView mExchangeInspectionList;
    MeridianText mExchangeInstructionTitle;
    MeridianText mItemToExchangeTextView;
    private boolean mShowExchangeInspectionList;
    private boolean mShowExchangeInstructionTitle;
    private boolean mShowItemToExchange;
    private boolean mShowVerifyExchangeInstructionTitle;
    MeridianText mVerifyExchangeInstructionTitle;

    public ExchangeInspectionView(Context context) {
        super(context);
        inflateView();
    }

    public ExchangeInspectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public ExchangeInspectionView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void inflateView() {
        ExchangeInspectionViewBinding exchangeInspectionViewBindingInflate = ExchangeInspectionViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.binding = exchangeInspectionViewBindingInflate;
        this.mExchangeInspectionLayout = exchangeInspectionViewBindingInflate.exchangeInspectionLayout;
        this.mVerifyExchangeInstructionTitle = exchangeInspectionViewBindingInflate.verifyExchangeInstructionsTitle;
        this.mExchangeInstructionTitle = exchangeInspectionViewBindingInflate.exchangeInstructionsTitle;
        this.mItemToExchangeTextView = exchangeInspectionViewBindingInflate.itemToVerifyForExchange;
        this.mExchangeInspectionList = exchangeInspectionViewBindingInflate.exchangeInspectionList;
    }

    private void initView() {
        this.mExchangeInspectionLayout.setVisibility(0);
        if (this.mShowVerifyExchangeInstructionTitle) {
            this.mVerifyExchangeInstructionTitle.setVisibility(0);
        } else {
            this.mVerifyExchangeInstructionTitle.setVisibility(8);
        }
        if (this.mShowExchangeInstructionTitle) {
            this.mExchangeInstructionTitle.setVisibility(0);
        } else {
            this.mExchangeInstructionTitle.setVisibility(8);
        }
        if (this.mShowItemToExchange) {
            this.mItemToExchangeTextView.setVisibility(0);
        } else {
            this.mItemToExchangeTextView.setVisibility(8);
        }
        if (!this.mShowExchangeInspectionList) {
            this.mExchangeInspectionList.setVisibility(8);
        } else {
            this.mExchangeInspectionList.setVisibility(0);
            setListViewHeight(this.mExchangeInspectionList);
        }
    }

    private void setListViewHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(listView.getWidth(), 0);
        View view = null;
        int measuredHeight = 0;
        for (int i2 = 0; i2 < adapter.getCount(); i2++) {
            view = adapter.getView(i2, view, listView);
            if (i2 == 0) {
                view.setLayoutParams(new ViewGroup.LayoutParams(iMakeMeasureSpec, -2));
            }
            view.measure(iMakeMeasureSpec, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = ((adapter.getCount() - 1) * listView.getDividerHeight()) + measuredHeight;
        listView.setLayoutParams(layoutParams);
    }

    public void setExchangeInspectionList(Context context, List<String> list) {
        ExchangeInspectionsListAdapter exchangeInspectionsListAdapter = new ExchangeInspectionsListAdapter(context, list);
        this.mAdapter = exchangeInspectionsListAdapter;
        this.mExchangeInspectionList.setAdapter((ListAdapter) exchangeInspectionsListAdapter);
        setListViewHeight(this.mExchangeInspectionList);
    }

    public void setExchangeInstructionTitle(String str) {
        this.mExchangeInstructionTitle.setText(str);
    }

    public void setItemToExchange(String str) {
        this.mItemToExchangeTextView.setText(str);
    }

    public void setShowExchangeInspectionList(boolean z2) {
        this.mShowExchangeInspectionList = z2;
        invalidate();
        requestLayout();
        initView();
    }

    public void setShowExchangeInstructionTitle(boolean z2) {
        this.mShowExchangeInstructionTitle = z2;
        invalidate();
        requestLayout();
        initView();
    }

    public void setShowItemToExchange(boolean z2) {
        this.mShowItemToExchange = z2;
        invalidate();
        requestLayout();
        initView();
    }

    public void setShowVerifyExchangeInstructionTitle(boolean z2) {
        this.mShowVerifyExchangeInstructionTitle = z2;
        invalidate();
        requestLayout();
        initView();
    }

    public void setVerifyExchangeInstructionTitle(String str) {
        this.mVerifyExchangeInstructionTitle.setText(str);
    }
}
