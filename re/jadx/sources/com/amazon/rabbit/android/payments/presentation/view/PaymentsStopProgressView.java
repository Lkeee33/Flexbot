package com.amazon.rabbit.android.payments.presentation.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.amazon.rabbit.android.payments.sdk.R;
import com.amazon.rabbit.android.payments.sdk.databinding.ViewStopProgressBinding;

/* JADX INFO: loaded from: classes9.dex */
public class PaymentsStopProgressView extends RelativeLayout {
    private ImageView mBottomLine;
    private View mGeoPinIndex;
    private ImageView mSmallCircle;
    private ImageView mTopLine;

    public enum LineStyle {
        GONE(0),
        SOLID(R.color.lightgrayaccent),
        DASHED(R.drawable.dashline);

        private final int mBackgroundId;

        LineStyle(int i2) {
            this.mBackgroundId = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getBackgroundId() {
            return this.mBackgroundId;
        }
    }

    public PaymentsStopProgressView(Context context) {
        super(context);
        inflateView();
    }

    public PaymentsStopProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public PaymentsStopProgressView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void handleLineStyle(ImageView imageView, LineStyle lineStyle) {
        if (lineStyle == LineStyle.GONE) {
            imageView.setVisibility(8);
            return;
        }
        if (lineStyle == LineStyle.DASHED) {
            imageView.setImageResource(R.drawable.dashline);
        }
        imageView.setVisibility(0);
        imageView.setImageDrawable(null);
        imageView.setBackgroundResource(lineStyle.getBackgroundId());
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.meridianThemeForegroundPrimaryDisabled, typedValue, true);
        imageView.setBackgroundTintList(ColorStateList.valueOf(typedValue.data));
    }

    private void inflateView() {
        ViewStopProgressBinding viewStopProgressBindingInflate = ViewStopProgressBinding.inflate(LayoutInflater.from(getContext()), this);
        setLayoutDirection(0);
        this.mTopLine = viewStopProgressBindingInflate.itineraryTopLine;
        this.mBottomLine = viewStopProgressBindingInflate.itineraryBottomLine;
        this.mSmallCircle = viewStopProgressBindingInflate.itinerarySmallCircle;
        this.mGeoPinIndex = viewStopProgressBindingInflate.itineraryStopGeoPinIndex;
    }

    public void setBottomLineStyle(LineStyle lineStyle) {
        handleLineStyle(this.mBottomLine, lineStyle);
    }

    public void setCodSummaryStopMarker() {
        this.mGeoPinIndex.setVisibility(4);
        this.mSmallCircle.setVisibility(0);
    }

    public void setTopLineStyle(LineStyle lineStyle) {
        handleLineStyle(this.mTopLine, lineStyle);
    }
}
