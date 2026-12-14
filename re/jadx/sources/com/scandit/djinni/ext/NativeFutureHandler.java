package com.scandit.djinni.ext;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes19.dex */
public class NativeFutureHandler<T> implements Future.FutureHandler<T> {
    private final long mNativeFunc;
    private final long mNativePromise;

    public NativeFutureHandler(long j2, long j3) {
        this.mNativeFunc = j2;
        this.mNativePromise = j3;
    }

    private static native void nativeHandleResult(long j2, long j3, Object obj, Throwable th);

    @Override // com.scandit.djinni.ext.Future.FutureHandler
    public void handleResult(Future<T> future) throws ExecutionException, InterruptedException {
        Throwable th;
        T t2;
        try {
            t2 = future.get();
            th = null;
        } catch (Throwable th2) {
            th = th2;
            t2 = null;
        }
        nativeHandleResult(this.mNativeFunc, this.mNativePromise, t2, th);
    }
}
