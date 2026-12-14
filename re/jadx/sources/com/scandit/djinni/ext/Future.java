package com.scandit.djinni.ext;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes19.dex */
public class Future<T> implements java.util.concurrent.Future<T> {
    private AtomicReference<SharedState<T>> _sharedState;

    @FunctionalInterface
    public interface FutureHandler<U> {
        void handleResult(Future<U> future) throws Throwable;
    }

    @FunctionalInterface
    public interface FutureHandlerWithReturn<U, R> {
        R handleResult(Future<U> future) throws Throwable;
    }

    public Future(SharedState<T> sharedState) {
        this._sharedState = new AtomicReference<>(sharedState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$then$0(FutureHandler futureHandler, Promise promise, SharedState sharedState) {
        try {
            futureHandler.handleResult(new Future(sharedState));
            promise.setValue(null);
        } catch (Throwable th) {
            promise.setException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lambda$then$1(Promise promise, FutureHandlerWithReturn futureHandlerWithReturn, SharedState sharedState) {
        try {
            promise.setValue(futureHandlerWithReturn.handleResult(new Future(sharedState)));
        } catch (Throwable th) {
            promise.setException(th);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        try {
            return get(0L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException unused) {
            return null;
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        T t2;
        SharedState<T> andSet = this._sharedState.getAndSet(null);
        synchronized (andSet) {
            while (!andSet.isReady()) {
                try {
                    andSet.wait(timeUnit.toMillis(j2));
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (andSet.exception != null) {
                throw new ExecutionException(andSet.exception.getMessage(), andSet.exception);
            }
            t2 = andSet.value;
        }
        return t2;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return isReady();
    }

    public boolean isReady() {
        boolean zIsReady;
        SharedState<T> sharedState = this._sharedState.get();
        synchronized (sharedState) {
            zIsReady = sharedState.isReady();
        }
        return zIsReady;
    }

    public Future<Void> then(final FutureHandler<T> futureHandler) {
        final Promise promise = new Promise();
        Future<Void> future = promise.getFuture();
        SharedState.Continuation<T> continuation = new SharedState.Continuation() { // from class: com.scandit.djinni.ext.Future$$ExternalSyntheticLambda0
            @Override // com.scandit.djinni.ext.SharedState.Continuation
            public final void handleResult(SharedState sharedState) {
                Future.lambda$then$0(futureHandler, promise, sharedState);
            }
        };
        SharedState<T> sharedState = null;
        SharedState<T> andSet = this._sharedState.getAndSet(null);
        synchronized (andSet) {
            if (andSet.isReady()) {
                sharedState = andSet;
            } else {
                andSet.handler = continuation;
            }
        }
        if (sharedState != null) {
            continuation.handleResult(sharedState);
        }
        return future;
    }

    public <R> Future<R> then(final FutureHandlerWithReturn<T, R> futureHandlerWithReturn) {
        final Promise promise = new Promise();
        Future<R> future = promise.getFuture();
        SharedState.Continuation<T> continuation = new SharedState.Continuation() { // from class: com.scandit.djinni.ext.Future$$ExternalSyntheticLambda1
            @Override // com.scandit.djinni.ext.SharedState.Continuation
            public final void handleResult(SharedState sharedState) {
                Future.lambda$then$1(promise, futureHandlerWithReturn, sharedState);
            }
        };
        SharedState<T> sharedState = null;
        SharedState<T> andSet = this._sharedState.getAndSet(null);
        synchronized (andSet) {
            if (andSet.isReady()) {
                sharedState = andSet;
            } else {
                andSet.handler = continuation;
            }
        }
        if (sharedState != null) {
            continuation.handleResult(sharedState);
        }
        return future;
    }
}
