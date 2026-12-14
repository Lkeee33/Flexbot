package com.amazon.rabbit.android.presentation.stopdetail.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.rabbit.R;
import com.amazon.rabbit.databinding.FriendlyDirectionsDetailViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public class FriendlyDirectionsDetailView extends LinearLayout {
    TextView mDirections;
    TextView mTitle;

    public FriendlyDirectionsDetailView(Context context) {
        super(context);
        inflateView();
    }

    public FriendlyDirectionsDetailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public FriendlyDirectionsDetailView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void inflateView() {
        FriendlyDirectionsDetailViewBinding friendlyDirectionsDetailViewBindingInflate = FriendlyDirectionsDetailViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.mTitle = friendlyDirectionsDetailViewBindingInflate.friendlyDirectionsTitle;
        this.mDirections = friendlyDirectionsDetailViewBindingInflate.friendlyDirectionsDetailDirections;
    }

    public void bind(String str) {
        this.mDirections.setText(str);
    }

    public void bindWithStyle(String str) {
        this.mTitle.setTextAppearance(getContext(), R.style.Text_Mid_Headline_F_Bold);
        this.mDirections.setText(str);
        this.mDirections.setTextAppearance(getContext(), R.style.Text_Dark_Body);
    }
}
