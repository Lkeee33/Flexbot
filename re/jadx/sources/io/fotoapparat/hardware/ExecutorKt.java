package io.fotoapparat.hardware;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ExecutorKt {
    private static final ExecutorService loggingExecutor = Executors.newSingleThreadExecutor();
    private static final Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private static final ExecutorService pendingResultExecutor = Executors.newSingleThreadExecutor();
    private static final ExecutorService frameProcessingExecutor = Executors.newSingleThreadExecutor();

    public static final void executeLoggingThread(final Function0<Unit> function) {
        Intrinsics.checkParameterIsNotNull(function, "function");
        loggingExecutor.execute(new Runnable() { // from class: io.fotoapparat.hardware.ExecutorKt.executeLoggingThread.1
            @Override // java.lang.Runnable
            public final void run() {
                function.invoke();
            }
        });
    }

    public static final boolean executeMainThread(final Function0<Unit> function) {
        Intrinsics.checkParameterIsNotNull(function, "function");
        return mainThreadHandler.post(new Runnable() { // from class: io.fotoapparat.hardware.ExecutorKt.executeMainThread.1
            @Override // java.lang.Runnable
            public final void run() {
                function.invoke();
            }
        });
    }

    public static final ExecutorService getFrameProcessingExecutor() {
        return frameProcessingExecutor;
    }

    public static final ExecutorService getPendingResultExecutor() {
        return pendingResultExecutor;
    }
}
