package com.amazon.rabbit.android.scanner;

import kotlin.Metadata;

/* JADX INFO: compiled from: OffRouteObserverHolder.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/scanner/OffRouteObserverHolder;", "", "<init>", "()V", "observer", "Lcom/amazon/rabbit/android/scanner/OffRouteBarcodeObserver;", "getObserver", "()Lcom/amazon/rabbit/android/scanner/OffRouteBarcodeObserver;", "setObserver", "(Lcom/amazon/rabbit/android/scanner/OffRouteBarcodeObserver;)V", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OffRouteObserverHolder {
    private volatile OffRouteBarcodeObserver observer;

    public final OffRouteBarcodeObserver getObserver() {
        return this.observer;
    }

    public final void setObserver(OffRouteBarcodeObserver offRouteBarcodeObserver) {
        this.observer = offRouteBarcodeObserver;
    }
}
