package com.amazon.rabbit.android.presentation.widget;

import android.view.View;

/* JADX INFO: loaded from: classes27.dex */
public abstract class DebouncedOnclickListener implements View.OnClickListener {
    private static final long DEFAULT_INTERVAL = 800;
    private long mLastClickTime;
    private long minInterval;

    public DebouncedOnclickListener() {
        this.minInterval = 800L;
        this.mLastClickTime = 0L;
    }

    public DebouncedOnclickListener(long j2) {
        this.mLastClickTime = 0L;
        this.minInterval = j2;
    }

    public abstract void doClick(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.mLastClickTime;
        this.mLastClickTime = jCurrentTimeMillis;
        if (j2 <= this.minInterval) {
            return;
        }
        doClick(view);
    }
}
