package com.scandit.internal.sdk.bar;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class LoggerHandler {

    @DjinniGenerated
    public static final class CppProxy extends LoggerHandler {
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);
    }

    public static native void addLogger(Logger logger);

    public static native void clearLoggers();

    public static native void debug(String str, String str2);

    public static native void error(String str, String str2);

    public static native void info(String str, String str2);

    public static native void log(LogPriority logPriority, String str, String str2);

    public static native void removeLogger(Logger logger);

    public static native void verbose(String str, String str2);

    public static native void warning(String str, String str2);

    public static native void wtf(String str, String str2);
}
