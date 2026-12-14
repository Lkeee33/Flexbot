package com.withpersona.sdk2.inquiry.internal.error_reporting;

import android.content.Context;
import com.withpersona.sdk2.inquiry.error_reporting.ExceptionLogger;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorHandler.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ErrorHandler {
    public List<? extends File> directoriesToDeleteOnError;
    public final ExceptionLogger exceptionLogger;
    public boolean isErrorHandlerEnabled;
    public boolean isExceptionHandlerRegistered;

    public ErrorHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.isErrorHandlerEnabled = true;
        this.exceptionLogger = new ExceptionLogger(context);
        this.directoriesToDeleteOnError = CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerExceptionHandler$lambda$0(ErrorHandler errorHandler, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        Intrinsics.checkNotNull(th);
        errorHandler.recordError(th);
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    public final void recordError(Throwable e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        if (this.isErrorHandlerEnabled) {
            try {
                this.exceptionLogger.logException(e2);
            } catch (Exception unused) {
            }
            try {
                Iterator<T> it = this.directoriesToDeleteOnError.iterator();
                while (it.hasNext()) {
                    FilesKt__UtilsKt.deleteRecursively((File) it.next());
                }
            } catch (Exception unused2) {
            }
        }
    }
}
