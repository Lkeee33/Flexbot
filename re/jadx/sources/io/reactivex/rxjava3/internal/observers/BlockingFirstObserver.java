package io.reactivex.rxjava3.internal.observers;

/* JADX INFO: loaded from: classes6.dex */
public final class BlockingFirstObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.rxjava3.core.Observer
    public void onError(Throwable th) {
        if (this.value == null) {
            this.error = th;
        }
        countDown();
    }

    @Override // io.reactivex.rxjava3.core.Observer
    public void onNext(T t2) {
        if (this.value == null) {
            this.value = t2;
            this.upstream.dispose();
            countDown();
        }
    }
}
