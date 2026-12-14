package com.google.android.datatransport;

/* JADX INFO: loaded from: classes5.dex */
public interface Transport<T> {
    void send(Event<T> event);
}
