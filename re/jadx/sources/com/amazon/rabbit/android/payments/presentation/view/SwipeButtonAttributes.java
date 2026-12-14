package com.amazon.rabbit.android.payments.presentation.view;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes9.dex */
public abstract class SwipeButtonAttributes {
    private ImageView chevron;
    private float swipePercentThreshold;

    public ImageView getChevron() {
        return this.chevron;
    }

    public float getSwipePercentThreshold() {
        return this.swipePercentThreshold;
    }

    public abstract void onSwipeCancel();

    public abstract void onSwipeConfirm();

    public SwipeButtonAttributes setChevron(ImageView imageView) {
        this.chevron = imageView;
        return this;
    }

    public SwipeButtonAttributes setSwipePercentThreshold(float f2) {
        this.swipePercentThreshold = f2;
        return this;
    }
}
