package com.withpersona.sdk2.inquiry.internal.error_reporting;

import android.content.Context;
import com.withpersona.sdk2.inquiry.error_reporting.ExceptionLogger;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExceptionUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ExceptionUtilsKt {
    private static ErrorHandler errorHandler;

    public static final void clearLastError(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ExceptionLogger exceptionLogger = getErrorHandler(context).exceptionLogger;
        exceptionLogger.getClass();
        new File(exceptionLogger.errDir, "last_error.txt").delete();
    }

    private static final synchronized ErrorHandler createAndSetErrorHandler(Context context) {
        ErrorHandler errorHandler2 = errorHandler;
        if (errorHandler2 != null) {
            return errorHandler2;
        }
        ErrorHandler errorHandler3 = new ErrorHandler(context);
        errorHandler = errorHandler3;
        return errorHandler3;
    }

    public static final ErrorHandler getErrorHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ErrorHandler errorHandler2 = errorHandler;
        return errorHandler2 == null ? createAndSetErrorHandler(context) : errorHandler2;
    }

    public static final void registerExceptionHandler(Context context, List<? extends File> directoriesToDeleteOnError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(directoriesToDeleteOnError, "directoriesToDeleteOnError");
        final ErrorHandler errorHandler2 = getErrorHandler(context);
        synchronized (errorHandler2) {
            if (!errorHandler2.isExceptionHandlerRegistered) {
                errorHandler2.isExceptionHandlerRegistered = true;
                final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.withpersona.sdk2.inquiry.internal.error_reporting.ErrorHandler$$ExternalSyntheticLambda0
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        ErrorHandler.registerExceptionHandler$lambda$0(errorHandler2, defaultUncaughtExceptionHandler, thread, th);
                    }
                });
            }
        }
        Intrinsics.checkNotNullParameter(directoriesToDeleteOnError, "<set-?>");
        errorHandler2.directoriesToDeleteOnError = directoriesToDeleteOnError;
    }

    public static final void unregisterExceptionHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ErrorHandler errorHandler2 = getErrorHandler(context);
        synchronized (errorHandler2) {
            if (errorHandler2.isExceptionHandlerRegistered) {
                errorHandler2.isErrorHandlerEnabled = false;
            }
        }
    }
}
