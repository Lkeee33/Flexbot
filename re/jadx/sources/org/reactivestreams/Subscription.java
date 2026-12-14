package org.reactivestreams;

/* JADX INFO: loaded from: classes21.dex */
public interface Subscription {
    void cancel();

    void request(long j2);
}
