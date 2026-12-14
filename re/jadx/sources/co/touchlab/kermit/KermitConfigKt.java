package co.touchlab.kermit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KermitConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class KermitConfigKt {
    public static final MutableLoggerConfig mutableLoggerConfigInit(List<? extends LogWriter> logWriters) {
        Intrinsics.checkNotNullParameter(logWriters, "logWriters");
        Intrinsics.checkNotNullParameter(logWriters, "logWriters");
        JvmMutableLoggerConfig jvmMutableLoggerConfig = new JvmMutableLoggerConfig();
        jvmMutableLoggerConfig._minSeverity = BaseLoggerKt.getDEFAULT_MIN_SEVERITY();
        jvmMutableLoggerConfig._loggerList = logWriters;
        return jvmMutableLoggerConfig;
    }
}
