package com.amazon.rabbit.android.data.stops;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
public class MagicStopsEncryptionResult<T> extends Pair<T, T> {
    public MagicStopsEncryptionResult(T t2, T t3) {
        super(t2, t3);
    }

    public T getData() {
        return (T) ((Pair) this).first;
    }

    public T getInitializationVector() {
        return (T) ((Pair) this).second;
    }
}
