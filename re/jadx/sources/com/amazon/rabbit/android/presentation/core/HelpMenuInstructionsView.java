package com.amazon.rabbit.android.presentation.core;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.rabbit.databinding.HelpMenuInstructionsViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public class HelpMenuInstructionsView extends LinearLayout {
    TextView mInstructionsContent;

    public HelpMenuInstructionsView(Context context) {
        super(context);
        inflateView();
    }

    public HelpMenuInstructionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public HelpMenuInstructionsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void inflateView() {
        this.mInstructionsContent = HelpMenuInstructionsViewBinding.inflate(LayoutInflater.from(getContext()), this, true).helpMenuInstructionsContent;
    }

    public void setContent(CharSequence charSequence) {
        this.mInstructionsContent.setText(charSequence);
        requestLayout();
    }
}
