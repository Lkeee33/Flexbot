package com.bugsnag.android.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface Logger {
    public static final Global Global = Global.$$INSTANCE;

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bugsnag/android/performance/Logger$Global;", "Lcom/bugsnag/android/performance/Logger;", "<init>", "()V", "delegate", "Lcom/bugsnag/android/performance/Logger;", "getDelegate", "()Lcom/bugsnag/android/performance/Logger;", "setDelegate", "(Lcom/bugsnag/android/performance/Logger;)V", "bugsnag-android-performance-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Global implements Logger {
        static final /* synthetic */ Global $$INSTANCE = new Global();
        private static Logger delegate;

        private Global() {
        }

        public static void setDelegate(Logger logger) {
            delegate = logger;
        }

        @Override // com.bugsnag.android.performance.Logger
        public final void d(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Logger logger = delegate;
            if (logger != null) {
                logger.d(msg);
            }
        }

        @Override // com.bugsnag.android.performance.Logger
        public final void w(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Logger logger = delegate;
            if (logger != null) {
                logger.w(msg);
            }
        }

        @Override // com.bugsnag.android.performance.Logger
        public final void w(String msg, Throwable throwable) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Logger logger = delegate;
            if (logger != null) {
                logger.w(msg, throwable);
            }
        }
    }

    void d(String str);

    void w(String str);

    void w(String str, Throwable th);
}
