package io.ktor.client.plugins.logging;

import com.facebook.common.callercontext.ContextChain;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggerJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class LogcatLogger implements Logger {
    public final Logger fallback;
    public final Method method;

    public LogcatLogger(Class<?> logClass, Logger fallback) {
        Method declaredMethod;
        Intrinsics.checkNotNullParameter(logClass, "logClass");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        this.fallback = fallback;
        try {
            declaredMethod = logClass.getDeclaredMethod(ContextChain.TAG_INFRA, String.class, String.class);
        } catch (Throwable unused) {
            declaredMethod = null;
        }
        this.method = declaredMethod;
    }

    @Override // io.ktor.client.plugins.logging.Logger
    public final void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logger logger = this.fallback;
        Method method = this.method;
        if (method == null) {
            logger.log(message);
            return;
        }
        try {
            method.invoke(null, "Ktor Client", message);
        } catch (Throwable unused) {
            logger.log(message);
        }
    }
}
