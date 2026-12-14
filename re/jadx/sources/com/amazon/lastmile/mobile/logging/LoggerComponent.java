package com.amazon.lastmile.mobile.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggerComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\b\u0002\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0017¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/logging/LoggerComponent;", "", "providesLogger", "Lcom/amazon/lastmile/mobile/logging/Logger;", "logWriter", "Lcom/amazon/lastmile/mobile/logging/LogWriter;", "rootLoggingTag", "", "Lcom/amazon/lastmile/mobile/logging/RootLoggingTag;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LoggerComponent {

    /* JADX INFO: compiled from: LoggerComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Logger providesLogger(LoggerComponent loggerComponent, LogWriter logWriter, String rootLoggingTag) {
            Intrinsics.checkNotNullParameter(logWriter, "logWriter");
            Intrinsics.checkNotNullParameter(rootLoggingTag, "rootLoggingTag");
            return LoggerComponent.super.providesLogger(logWriter, rootLoggingTag);
        }
    }

    static /* synthetic */ Logger providesLogger$default(LoggerComponent loggerComponent, LogWriter logWriter, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesLogger");
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        return loggerComponent.providesLogger(logWriter, str);
    }

    default Logger providesLogger(LogWriter logWriter, String rootLoggingTag) {
        Intrinsics.checkNotNullParameter(logWriter, "logWriter");
        Intrinsics.checkNotNullParameter(rootLoggingTag, "rootLoggingTag");
        return new Logger(rootLoggingTag, null, logWriter, 2, null);
    }
}
