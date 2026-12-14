package co.touchlab.kermit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseLogger.kt */
/* JADX INFO: loaded from: classes22.dex */
public class BaseLogger {
    public final MutableLoggerConfig config;

    public BaseLogger(MutableLoggerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    public final void processLog(Severity severity, String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        for (LogWriter logWriter : this.config.getLogWriterList()) {
            logWriter.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(severity, "severity");
            logWriter.log(severity, message, tag, th);
        }
    }
}
