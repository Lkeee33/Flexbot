package com.amazon.rabbit.android.business.tasks;

/* JADX INFO: loaded from: classes28.dex */
public abstract class GatewayRunnable<T, E> implements Runnable {
    public Callback<T, E> mCallback;

    public GatewayRunnable(Callback<T, E> callback) {
        this.mCallback = callback;
    }

    public abstract T callApi();

    @Override // java.lang.Runnable
    public void run() {
        callApi();
    }
}
