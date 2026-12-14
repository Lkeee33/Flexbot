package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes22.dex */
public final class LottieTask<T> {
    public static Executor EXECUTOR = Executors.newCachedThreadPool();
    public final LinkedHashSet failureListeners;
    public final Handler handler;

    @Nullable
    public volatile LottieResult<T> result;
    public final LinkedHashSet successListeners;

    public class LottieFutureTask extends FutureTask<LottieResult<T>> {
        public LottieFutureTask(Callable<LottieResult<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            LottieTask lottieTask = LottieTask.this;
            if (isCancelled()) {
                return;
            }
            try {
                LottieTask.access$300(lottieTask, get());
            } catch (InterruptedException | ExecutionException e2) {
                LottieTask.access$300(lottieTask, new LottieResult(e2));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieTask() {
        throw null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieTask(Callable<LottieResult<T>> callable) {
        this.successListeners = new LinkedHashSet(1);
        this.failureListeners = new LinkedHashSet(1);
        this.handler = new Handler(Looper.getMainLooper());
        this.result = null;
        EXECUTOR.execute(new LottieFutureTask(callable));
    }

    public static void access$100(LottieTask lottieTask, Object obj) {
        synchronized (lottieTask) {
            Iterator it = new ArrayList(lottieTask.successListeners).iterator();
            while (it.hasNext()) {
                ((LottieListener) it.next()).onResult(obj);
            }
        }
    }

    public static void access$200(LottieTask lottieTask, Throwable th) {
        synchronized (lottieTask) {
            ArrayList arrayList = new ArrayList(lottieTask.failureListeners);
            if (arrayList.isEmpty()) {
                Logger.warning("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((LottieListener) it.next()).onResult(th);
            }
        }
    }

    public static void access$300(LottieTask lottieTask, LottieResult lottieResult) {
        if (lottieTask.result != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        lottieTask.result = lottieResult;
        lottieTask.handler.post(new Runnable() { // from class: com.airbnb.lottie.LottieTask.1
            @Override // java.lang.Runnable
            public final void run() {
                LottieTask lottieTask2 = LottieTask.this;
                if (lottieTask2.result == null) {
                    return;
                }
                LottieResult lottieResult2 = lottieTask2.result;
                V v2 = lottieResult2.value;
                if (v2 != 0) {
                    LottieTask.access$100(lottieTask2, v2);
                } else {
                    LottieTask.access$200(lottieTask2, lottieResult2.exception);
                }
            }
        });
    }

    public final synchronized void addFailureListener(LottieListener lottieListener) {
        try {
            if (this.result != null && this.result.exception != null) {
                lottieListener.onResult(this.result.exception);
            }
            this.failureListeners.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void addListener(LottieListener lottieListener) {
        try {
            if (this.result != null && this.result.value != null) {
                lottieListener.onResult(this.result.value);
            }
            this.successListeners.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
    }
}
