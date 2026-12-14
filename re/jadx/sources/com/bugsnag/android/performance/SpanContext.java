package com.bugsnag.android.performance;

import androidx.media3.common.util.BackgroundThreadStateHandler$$ExternalSyntheticLambda0;
import com.facebook.hermes.intl.Constants;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanContext.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface SpanContext {
    public static final Storage Storage = Storage.$$INSTANCE;

    /* JADX INFO: compiled from: SpanContext.kt */
    public static final class DefaultImpls {
        public static Runnable wrap(SpanContext spanContext, Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            return new BackgroundThreadStateHandler$$ExternalSyntheticLambda0(2, spanContext, runnable);
        }

        public static <T> Callable<T> wrap(final SpanContext spanContext, final Callable<T> callable) {
            Intrinsics.checkNotNullParameter(callable, "callable");
            return new Callable() { // from class: com.bugsnag.android.performance.SpanContext$DefaultImpls$$ExternalSyntheticLambda1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return SpanContext.DefaultImpls.wrap$lambda$1(spanContext, callable);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void wrap$lambda$0(SpanContext this$0, Runnable runnable) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(runnable, "$runnable");
            try {
                SpanContext.Storage.getClass();
                SpanContextStorage defaultStorage = Storage.getDefaultStorage();
                if (defaultStorage != null) {
                    defaultStorage.attach(this$0);
                }
                runnable.run();
            } finally {
                SpanContext.Storage.getClass();
                SpanContextStorage defaultStorage2 = Storage.getDefaultStorage();
                if (defaultStorage2 != null) {
                    defaultStorage2.detach(this$0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Object wrap$lambda$1(SpanContext this$0, Callable callable) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(callable, "$callable");
            try {
                SpanContext.Storage.getClass();
                SpanContextStorage defaultStorage = Storage.getDefaultStorage();
                if (defaultStorage != null) {
                    defaultStorage.attach(this$0);
                }
                return callable.call();
            } finally {
                SpanContext.Storage.getClass();
                SpanContextStorage defaultStorage2 = Storage.getDefaultStorage();
                if (defaultStorage2 != null) {
                    defaultStorage2.detach(this$0);
                }
            }
        }
    }

    /* JADX INFO: compiled from: SpanContext.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/performance/SpanContext$Storage;", "", "()V", "current", "Lcom/bugsnag/android/performance/SpanContext;", "getCurrent$annotations", "getCurrent", "()Lcom/bugsnag/android/performance/SpanContext;", "defaultStorage", "Lcom/bugsnag/android/performance/SpanContextStorage;", "getDefaultStorage$annotations", "getDefaultStorage", "()Lcom/bugsnag/android/performance/SpanContextStorage;", "setDefaultStorage", "(Lcom/bugsnag/android/performance/SpanContextStorage;)V", Constants.COLLATION_INVALID, "getInvalid$annotations", "getInvalid", "bugsnag-android-performance-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Storage {
        private static SpanContextStorage defaultStorage;
        static final /* synthetic */ Storage $$INSTANCE = new Storage();
        private static final SpanContext invalid = new SpanContext() { // from class: com.bugsnag.android.performance.SpanContext$Storage$invalid$1
            @Override // com.bugsnag.android.performance.SpanContext
            public final long getSpanId() {
                return 0L;
            }

            @Override // com.bugsnag.android.performance.SpanContext
            public final UUID getTraceId() {
                return new UUID(0L, 0L);
            }

            public final String toString() {
                return "InvalidContext";
            }
        };

        private Storage() {
        }

        public static SpanContext getCurrent() {
            SpanContext currentContext;
            SpanContextStorage spanContextStorage = defaultStorage;
            return (spanContextStorage == null || (currentContext = spanContextStorage.getCurrentContext()) == null) ? invalid : currentContext;
        }

        @JvmStatic
        public static /* synthetic */ void getCurrent$annotations() {
        }

        public static SpanContextStorage getDefaultStorage() {
            return defaultStorage;
        }

        @JvmStatic
        public static /* synthetic */ void getDefaultStorage$annotations() {
        }

        public static SpanContext getInvalid() {
            return invalid;
        }

        @JvmStatic
        public static /* synthetic */ void getInvalid$annotations() {
        }

        public static void setDefaultStorage(SpanContextStorage spanContextStorage) {
            defaultStorage = spanContextStorage;
        }
    }

    static SpanContext getCurrent() {
        Storage.getClass();
        return Storage.getCurrent();
    }

    static SpanContextStorage getDefaultStorage() {
        Storage.getClass();
        return Storage.getDefaultStorage();
    }

    static SpanContext getInvalid() {
        Storage.getClass();
        return Storage.getInvalid();
    }

    static void setDefaultStorage(SpanContextStorage spanContextStorage) {
        Storage.getClass();
        Storage.setDefaultStorage(spanContextStorage);
    }

    long getSpanId();

    UUID getTraceId();
}
