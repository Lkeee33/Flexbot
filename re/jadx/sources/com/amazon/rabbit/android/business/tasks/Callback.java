package com.amazon.rabbit.android.business.tasks;

/* JADX INFO: loaded from: classes28.dex */
public interface Callback<T, E> {
    void onExecutionStart();

    void onNetworkFailure();

    void onRequestFailed(E e2, int i2);

    void onSuccess(T t2);
}
