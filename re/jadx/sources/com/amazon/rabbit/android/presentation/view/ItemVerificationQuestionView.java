package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.meridian.alert.MeridianAlert;
import com.amazon.rabbit.databinding.ItemVerificationQuestionViewBinding;

/* JADX INFO: loaded from: classes27.dex */
public class ItemVerificationQuestionView extends LinearLayout {
    ItemVerificationQuestionViewBinding binding;
    TextView mQuestionText;
    TextView mQuestionTitle;
    MeridianAlert preverificationSuccessBanner;

    public ItemVerificationQuestionView(Context context) {
        super(context);
        inflateView();
    }

    public ItemVerificationQuestionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public ItemVerificationQuestionView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void inflateView() {
        ItemVerificationQuestionViewBinding itemVerificationQuestionViewBindingInflate = ItemVerificationQuestionViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.binding = itemVerificationQuestionViewBindingInflate;
        this.mQuestionTitle = itemVerificationQuestionViewBindingInflate.itemVerificationQuestionTitle;
        this.mQuestionText = itemVerificationQuestionViewBindingInflate.itemVerificationQuestionBody;
        this.preverificationSuccessBanner = itemVerificationQuestionViewBindingInflate.itemVerificationPreverificationSuccessBanner;
    }

    public void hidePreVerificationSuccessBanner() {
        this.preverificationSuccessBanner.setVisibility(8);
    }

    public void setQuestionText(String str) {
        setQuestionText(str, Integer.MAX_VALUE);
    }

    public void setQuestionText(String str, int i2) {
        this.mQuestionText.setText(str);
        this.mQuestionText.setMaxLines(i2);
    }

    public void setQuestionTitle(String str) {
        this.mQuestionTitle.setText(str);
        invalidate();
        requestLayout();
    }

    public void showPreVerificationSuccessBanner() {
        this.preverificationSuccessBanner.setVisibility(0);
    }
}
