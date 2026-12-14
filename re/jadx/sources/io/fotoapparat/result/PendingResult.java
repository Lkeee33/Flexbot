package io.fotoapparat.result;

import io.fotoapparat.exception.UnableToDecodeBitmapException;
import io.fotoapparat.log.Logger;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingResult.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PendingResult<T> {
    public static final Companion Companion = new Companion(0);
    public final Executor executor;
    public final Future<T> future;
    public final Logger logger;

    /* JADX INFO: compiled from: PendingResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/fotoapparat/result/PendingResult$Companion;", "", "<init>", "()V", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public PendingResult(Future<T> future, Logger logger, Executor executor) {
        Intrinsics.checkParameterIsNotNull(future, "future");
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        this.future = future;
        this.logger = logger;
        this.executor = executor;
    }

    public static final Object access$getResultUnsafe$p(PendingResult pendingResult) {
        return pendingResult.future.get();
    }

    public final void whenAvailable(final Function1<? super T, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.executor.execute(new Runnable() { // from class: io.fotoapparat.result.PendingResult.whenAvailable.1
            @Override // java.lang.Runnable
            public final void run() {
                Function1 function1 = callback;
                PendingResult pendingResult = PendingResult.this;
                try {
                    PendingResultKt.notifyCallbackOnMainThread(PendingResult.access$getResultUnsafe$p(pendingResult), function1);
                } catch (UnableToDecodeBitmapException unused) {
                    pendingResult.logger.log("Couldn't decode bitmap from byte array");
                } catch (InterruptedException unused2) {
                    pendingResult.logger.log("Couldn't deliver pending result: Camera stopped before delivering result.");
                } catch (CancellationException unused3) {
                    pendingResult.logger.log("Couldn't deliver pending result: Camera operation was cancelled.");
                } catch (ExecutionException unused4) {
                    pendingResult.logger.log("Couldn't deliver pending result: Operation failed internally.");
                    function1.invoke(null);
                }
            }
        });
    }
}
