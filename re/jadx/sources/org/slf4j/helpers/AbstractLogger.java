package org.slf4j.helpers;

import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractLogger implements Logger, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;

    @Override // org.slf4j.Logger
    public final void debug(Object obj) {
        handleNormalizedLoggingCall(Level.DEBUG, "Evaluating path: {}", new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void debug(String str) {
        handleNormalizedLoggingCall(Level.DEBUG, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void debug(String str, Throwable th) {
        handleNormalizedLoggingCall(Level.DEBUG, str, null, th);
    }

    @Override // org.slf4j.Logger
    public final void debug(String str, Object... objArr) {
        handleArgArrayCall(Level.DEBUG, str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void error(Object obj) {
        handleNormalizedLoggingCall(Level.ERROR, "Got fatal error in worker thread {}", new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void error(Object obj, Object obj2) {
        Level level = Level.ERROR;
        if (obj2 instanceof Throwable) {
            handleNormalizedLoggingCall(level, "Uncaught exception in thread {}: {}", new Object[]{obj}, (Throwable) obj2);
        } else {
            handleNormalizedLoggingCall(level, "Uncaught exception in thread {}: {}", new Object[]{obj, obj2}, null);
        }
    }

    @Override // org.slf4j.Logger
    public final void error(String str) {
        handleNormalizedLoggingCall(Level.ERROR, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void error(String str, Throwable th) {
        handleNormalizedLoggingCall(Level.ERROR, str, null, th);
    }

    @Override // org.slf4j.Logger
    public final void error(String str, Object... objArr) {
        handleArgArrayCall(Level.ERROR, str, objArr);
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return null;
    }

    public final void handleArgArrayCall(Level level, String str, Object[] objArr) {
        Throwable throwableCandidate = MessageFormatter.getThrowableCandidate(objArr);
        if (throwableCandidate != null) {
            handleNormalizedLoggingCall(level, str, MessageFormatter.trimmedCopy(objArr), throwableCandidate);
        } else {
            handleNormalizedLoggingCall(level, str, objArr, null);
        }
    }

    public abstract void handleNormalizedLoggingCall(Level level, String str, Object[] objArr, Throwable th);

    @Override // org.slf4j.Logger
    public final void info(String str) {
        handleNormalizedLoggingCall(Level.INFO, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void info(String str, Throwable th) {
        handleNormalizedLoggingCall(Level.INFO, str, null, th);
    }

    @Override // org.slf4j.Logger
    public final void info(String str, Object... objArr) {
        handleArgArrayCall(Level.INFO, str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void trace(Object obj, Object obj2, String str) {
        Level level = Level.TRACE;
        if (obj2 instanceof Throwable) {
            handleNormalizedLoggingCall(level, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            handleNormalizedLoggingCall(level, str, new Object[]{obj, obj2}, null);
        }
    }

    @Override // org.slf4j.Logger
    public final void trace(Object obj, String str) {
        handleNormalizedLoggingCall(Level.TRACE, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void trace(String str) {
        handleNormalizedLoggingCall(Level.TRACE, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void trace(String str, Throwable th) {
        handleNormalizedLoggingCall(Level.TRACE, str, null, th);
    }

    @Override // org.slf4j.Logger
    public final void trace(String str, Object... objArr) {
        handleArgArrayCall(Level.TRACE, str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void warn(String str) {
        handleNormalizedLoggingCall(Level.WARN, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void warn(String str, Throwable th) {
        handleNormalizedLoggingCall(Level.WARN, str, null, th);
    }

    @Override // org.slf4j.Logger
    public final void warn(String str, Object... objArr) {
        handleArgArrayCall(Level.WARN, str, objArr);
    }
}
