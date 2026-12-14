package com.amazon.rabbit.lux.errors;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitLuxError.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\u001b\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lux/errors/RabbitLuxError;", "", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "PublishTaskExecutionError", "LuxUnhandledEventError", "BufferOverflowError", "Lcom/amazon/rabbit/lux/errors/RabbitLuxError$BufferOverflowError;", "Lcom/amazon/rabbit/lux/errors/RabbitLuxError$LuxUnhandledEventError;", "Lcom/amazon/rabbit/lux/errors/RabbitLuxError$PublishTaskExecutionError;", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RabbitLuxError {
    public static final int $stable = 8;
    private final String message;
    private final Throwable throwable;

    /* JADX INFO: compiled from: RabbitLuxError.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lux/errors/RabbitLuxError$BufferOverflowError;", "Lcom/amazon/rabbit/lux/errors/RabbitLuxError;", "<init>", "()V", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BufferOverflowError extends RabbitLuxError {
        public static final BufferOverflowError INSTANCE = new BufferOverflowError();
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        private BufferOverflowError() {
            super("The buffer is full or closed and cannot accept any more messages.", null, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: RabbitLuxError.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/lux/errors/RabbitLuxError$LuxUnhandledEventError;", "Lcom/amazon/rabbit/lux/errors/RabbitLuxError;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LuxUnhandledEventError extends RabbitLuxError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LuxUnhandledEventError(Throwable throwable) {
            super("An unhandled exception occurred while processing a lux event.", throwable, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }
    }

    /* JADX INFO: compiled from: RabbitLuxError.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/lux/errors/RabbitLuxError$PublishTaskExecutionError;", "Lcom/amazon/rabbit/lux/errors/RabbitLuxError;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PublishTaskExecutionError extends RabbitLuxError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PublishTaskExecutionError(Throwable throwable) {
            super("An exception occurred while executing a publish task in the worker thread.", throwable, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }
    }

    private RabbitLuxError(String str, Throwable th) {
        this.message = str;
        this.throwable = th;
    }

    public /* synthetic */ RabbitLuxError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    public final String getMessage() {
        return this.message;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }
}
