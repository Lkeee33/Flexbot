package com.amazon.rabbit.android.presentation.widget;

import android.os.SystemClock;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes27.dex */
public abstract class DebouncedOnItemClickListener implements AdapterView.OnItemClickListener {
    private static final long DEFAULT_INTERVAL = 800;
    private long mLastClickTime;
    private long minInterval;

    public DebouncedOnItemClickListener() {
        this.minInterval = 800L;
        this.mLastClickTime = 0L;
    }

    public DebouncedOnItemClickListener(long j2) {
        this.mLastClickTime = 0L;
        this.minInterval = j2;
    }

    public abstract void doItemClick(AdapterView<?> adapterView, View view, int i2, long j2);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = jElapsedRealtime - this.mLastClickTime;
        this.mLastClickTime = jElapsedRealtime;
        if (j3 <= this.minInterval) {
            return;
        }
        doItemClick(adapterView, view, i2, j2);
    }
}
