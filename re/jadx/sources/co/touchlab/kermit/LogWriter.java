package co.touchlab.kermit;

import kotlin.Metadata;

/* JADX INFO: compiled from: LogWriter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/touchlab/kermit/LogWriter;", "", "<init>", "()V", "kermit-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LogWriter {
    public static /* synthetic */ void log$default(LogWriter logWriter, Severity severity, String str, String str2, Throwable th, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i2 & 8) != 0) {
            th = null;
        }
        logWriter.log(severity, str, str2, th);
    }

    public abstract void log(Severity severity, String str, String str2, Throwable th);
}
