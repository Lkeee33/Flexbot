package com.amazon.rabbit.android.metrics.eventbus;

import android.os.Handler;
import android.os.Looper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public class MainThreadBus extends Bus {
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    @Override // com.squareup.otto.Bus
    public void post(final Object obj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.post(obj);
        } else {
            this.mHandler.post(new Runnable() { // from class: com.amazon.rabbit.android.metrics.eventbus.MainThreadBus.1
                @Override // java.lang.Runnable
                public void run() {
                    MainThreadBus.super.post(obj);
                }
            });
        }
    }
}
