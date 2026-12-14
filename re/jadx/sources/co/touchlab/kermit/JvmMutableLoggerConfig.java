package co.touchlab.kermit;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JvmMutableLoggerConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class JvmMutableLoggerConfig implements MutableLoggerConfig {
    public volatile List<? extends LogWriter> _loggerList;
    public volatile Severity _minSeverity;

    private static /* synthetic */ void get_loggerList$annotations() {
    }

    private static /* synthetic */ void get_minSeverity$annotations() {
    }

    @Override // co.touchlab.kermit.MutableLoggerConfig
    public final List<LogWriter> getLogWriterList() {
        return this._loggerList;
    }

    @Override // co.touchlab.kermit.MutableLoggerConfig
    public final Severity getMinSeverity() {
        return this._minSeverity;
    }

    @Override // co.touchlab.kermit.MutableLoggerConfig
    public final void setLogWriterList(List<? extends LogWriter> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this) {
            this._loggerList = value;
            Unit unit = Unit.INSTANCE;
        }
    }
}
