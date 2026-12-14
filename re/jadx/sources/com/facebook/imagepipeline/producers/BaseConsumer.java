package com.facebook.imagepipeline.producers;

import android.annotation.SuppressLint;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes4.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class BaseConsumer<T> implements Consumer<T> {
    private boolean mIsFinished = false;

    public static boolean isLast(int i2) {
        return (i2 & 1) == 1;
    }

    public static boolean isNotLast(int i2) {
        return !isLast(i2);
    }

    @SuppressLint({"WrongConstant"})
    public static int simpleStatusForIsLast(boolean z2) {
        return z2 ? 1 : 0;
    }

    public static boolean statusHasAnyFlag(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    public static boolean statusHasFlag(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static int turnOffStatusFlag(int i2, int i3) {
        return i2 & (~i3);
    }

    public static int turnOnStatusFlag(int i2, int i3) {
        return i2 | i3;
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onCancellation() {
        if (this.mIsFinished) {
            return;
        }
        this.mIsFinished = true;
        try {
            onCancellationImpl();
        } catch (Exception e2) {
            onUnhandledException(e2);
        }
    }

    public abstract void onCancellationImpl();

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onFailure(Throwable th) {
        if (this.mIsFinished) {
            return;
        }
        this.mIsFinished = true;
        try {
            onFailureImpl(th);
        } catch (Exception e2) {
            onUnhandledException(e2);
        }
    }

    public abstract void onFailureImpl(Throwable th);

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onNewResult(T t2, int i2) {
        if (this.mIsFinished) {
            return;
        }
        this.mIsFinished = isLast(i2);
        try {
            onNewResultImpl(t2, i2);
        } catch (Exception e2) {
            onUnhandledException(e2);
        }
    }

    public abstract void onNewResultImpl(T t2, int i2);

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void onProgressUpdate(float f2) {
        if (this.mIsFinished) {
            return;
        }
        try {
            onProgressUpdateImpl(f2);
        } catch (Exception e2) {
            onUnhandledException(e2);
        }
    }

    public void onProgressUpdateImpl(float f2) {
    }

    public void onUnhandledException(Exception exc) {
        FLog.wtf(getClass(), "unhandled exception", exc);
    }
}
