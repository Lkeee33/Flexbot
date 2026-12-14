package io.fotoapparat.concurrent;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.weblab.metrics.MetricConstants;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraExecutor.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/concurrent/CameraExecutor;", "", MetricConstants.MetricKey.OPERATION, "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class CameraExecutor {
    public final LinkedList<Future<?>> cancellableTasksQueue;
    public final ExecutorService executor;

    /* JADX INFO: compiled from: CameraExecutor.kt */
    public static final class Operation<T> {
        public final boolean cancellable;
        public final Function0<T> function;

        /* JADX WARN: Multi-variable type inference failed */
        public Operation(boolean z2, Function0<? extends T> function) {
            Intrinsics.checkParameterIsNotNull(function, "function");
            this.cancellable = z2;
            this.function = function;
        }

        public static Operation copy$default(Operation operation, boolean z2, Function0 function, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = operation.cancellable;
            }
            if ((i2 & 2) != 0) {
                function = operation.function;
            }
            operation.getClass();
            Intrinsics.checkParameterIsNotNull(function, "function");
            return new Operation(z2, function);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Operation)) {
                return false;
            }
            Operation operation = (Operation) obj;
            return this.cancellable == operation.cancellable && Intrinsics.areEqual(this.function, operation.function);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public final int hashCode() {
            boolean z2 = this.cancellable;
            ?? r0 = z2;
            if (z2) {
                r0 = 1;
            }
            int i2 = r0 * 31;
            Function0<T> function0 = this.function;
            return i2 + (function0 != null ? function0.hashCode() : 0);
        }

        public final String toString() {
            return "Operation(cancellable=" + this.cancellable + ", function=" + this.function + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public CameraExecutor() {
        this(0);
    }

    public CameraExecutor(int i2) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Intrinsics.checkExpressionValueIsNotNull(executor, "Executors.newSingleThreadExecutor()");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        this.executor = executor;
        this.cancellableTasksQueue = new LinkedList<>();
    }

    public static final boolean access$isPending$p(CameraExecutor cameraExecutor, Future future) {
        cameraExecutor.getClass();
        return (future.isCancelled() || future.isDone()) ? false : true;
    }

    public final <T> Future<T> execute(final Operation<? extends T> operation) {
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        Future<T> future = this.executor.submit(new Callable<T>() { // from class: io.fotoapparat.concurrent.CameraExecutor$execute$future$1
            @Override // java.util.concurrent.Callable
            public final T call() {
                return operation.function.invoke();
            }
        });
        boolean z2 = operation.cancellable;
        LinkedList<Future<?>> linkedList = this.cancellableTasksQueue;
        if (z2) {
            linkedList.add(future);
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) linkedList, (Function1) new CameraExecutor$cleanUpCancelledTasks$1(this, 0));
        Intrinsics.checkExpressionValueIsNotNull(future, "future");
        return future;
    }
}
