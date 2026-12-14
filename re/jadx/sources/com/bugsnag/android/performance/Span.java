package com.bugsnag.android.performance;

import java.io.Closeable;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Span.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface Span extends SpanContext, Closeable, HasAttributes {

    /* JADX INFO: compiled from: Span.kt */
    public static final class DefaultImpls {
        public static void close(Span span) {
            span.end();
        }

        public static Runnable wrap(Span span, Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            return SpanContext.DefaultImpls.wrap(span, runnable);
        }

        public static <T> Callable<T> wrap(Span span, Callable<T> callable) {
            Intrinsics.checkNotNullParameter(callable, "callable");
            return SpanContext.DefaultImpls.wrap(span, callable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void end();

    void end(long j2);

    String getName();

    boolean isEnded();
}
