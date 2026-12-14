package com.bugsnag.android;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public final class Error implements JsonStream.Streamable {
    public final ErrorInternal impl;
    public final Logger logger;

    public Error(@NonNull ErrorInternal errorInternal, @NonNull Logger logger) {
        this.impl = errorInternal;
        this.logger = logger;
    }

    public static List<Error> createError(@NonNull Throwable th, @NonNull Collection<String> collection, boolean z2, @NonNull Logger logger) {
        StackTraceElement[] stackTrace;
        ErrorInternal.Companion.getClass();
        List<Throwable> listSafeUnrollCauses = ThrowableUtils.safeUnrollCauses(th);
        ArrayList arrayList = new ArrayList();
        for (Throwable th2 : listSafeUnrollCauses) {
            if (z2) {
                stackTrace = th2.getStackTrace();
                if (stackTrace == null) {
                    stackTrace = new StackTraceElement[0];
                }
            } else {
                stackTrace = new StackTraceElement[0];
            }
            arrayList.add(new Error(new ErrorInternal(th2.getClass().getName(), th2.getLocalizedMessage(), new Stacktrace(stackTrace, collection, logger), ErrorType.ANDROID), logger));
        }
        return arrayList;
    }

    public final void setErrorClass(@NonNull String str) {
        if (str != null) {
            this.impl.errorClass = str;
        } else {
            this.logger.e("Invalid null value supplied to error.errorClass, ignoring");
        }
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(@NonNull JsonStream jsonStream) throws Throwable {
        this.impl.toStream(jsonStream);
    }
}
