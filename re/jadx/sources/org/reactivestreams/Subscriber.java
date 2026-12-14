package org.reactivestreams;

/* JADX INFO: loaded from: classes21.dex */
public interface Subscriber<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t2);

    void onSubscribe(Subscription subscription);
}
