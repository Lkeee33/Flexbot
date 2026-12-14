package com.amazon.rabbit.android.presentation.view;

import a.C0742g$$ExternalSyntheticOutline0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.rabbit.R;
import com.amazon.rabbit.databinding.NextDeliveryDistanceViewBinding;

/* JADX INFO: loaded from: classes27.dex */
public class NextDeliveryDistanceView extends LinearLayout {
    TextView mNextDeliveryDistance;

    public enum DistanceUnit {
        MILES("m"),
        KMS("km");

        public final String value;

        DistanceUnit(String str) {
            this.value = str;
        }
    }

    public NextDeliveryDistanceView(Context context) {
        super(context);
        inflateView();
    }

    public NextDeliveryDistanceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public NextDeliveryDistanceView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void inflateView() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        setBackgroundColor(getResources().getColor(R.color.white));
        this.mNextDeliveryDistance = NextDeliveryDistanceViewBinding.inflate(LayoutInflater.from(getContext()), this).nextDeliveryDistanceText;
        initView();
    }

    private void initView() {
        if (isInEditMode()) {
            setDistance("2", DistanceUnit.KMS);
        }
    }

    public void setDistance(String str, DistanceUnit distanceUnit) {
        String str2 = String.format(getContext().getString(R.string.next_delivery_distance_text), str, distanceUnit.value);
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " ");
        sbM.append(distanceUnit.value);
        this.mNextDeliveryDistance.setText(ViewsUtil.prepareSpannableStringForPattern(str2, sbM.toString(), R.style.Text_Mid_Headline_F_Bold, getContext()));
    }
}
