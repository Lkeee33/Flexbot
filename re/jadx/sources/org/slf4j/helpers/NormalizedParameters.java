package org.slf4j.helpers;

import org.slf4j.event.LoggingEvent;

/* JADX INFO: loaded from: classes21.dex */
public final class NormalizedParameters {
    public final Object[] arguments;
    public final String message;

    public NormalizedParameters(String str, Object[] objArr) {
        this.message = str;
        this.arguments = objArr;
    }

    public static Throwable getThrowableCandidate(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    public static NormalizedParameters normalize(String str, Object[] objArr, Throwable th) {
        if (th != null) {
            return new NormalizedParameters(str, objArr);
        }
        if (objArr == null || objArr.length == 0) {
            return new NormalizedParameters(str, objArr);
        }
        return getThrowableCandidate(objArr) != null ? new NormalizedParameters(str, MessageFormatter.trimmedCopy(objArr)) : new NormalizedParameters(str, objArr);
    }

    public static NormalizedParameters normalize(LoggingEvent loggingEvent) {
        return normalize(loggingEvent.getMessage(), loggingEvent.getArgumentArray(), loggingEvent.getThrowable());
    }

    public static Object[] trimmedCopy(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        return objArr2;
    }
}
