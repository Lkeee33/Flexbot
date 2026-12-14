package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes27.dex */
public class CarouselViewPager extends WrapContentViewPager {
    public CarouselViewPager(Context context) {
        super(context);
    }

    public CarouselViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.amazon.rabbit.android.presentation.view.WrapContentViewPager
    public int getMaxHeightOfChildren(int i2) {
        return Math.min(getMeasuredHeight(), super.getMaxHeightOfChildren(i2));
    }
}
