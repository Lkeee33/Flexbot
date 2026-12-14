package io.rsocket.kotlin.logging;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultLoggerFactory.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class JavaLogger implements Logger {
    public static final Companion Companion = new Companion(0);
    public final java.util.logging.Logger jLogger;
    public final String tag;

    /* JADX INFO: compiled from: DefaultLoggerFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/rsocket/kotlin/logging/JavaLogger$Companion;", "Lio/rsocket/kotlin/logging/LoggerFactory;", "<init>", "()V", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements LoggerFactory {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // io.rsocket.kotlin.logging.LoggerFactory
        public final JavaLogger logger(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new JavaLogger(tag);
        }
    }

    /* JADX INFO: compiled from: DefaultLoggerFactory.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoggingLevel.values().length];
            iArr[LoggingLevel.TRACE.ordinal()] = 1;
            iArr[LoggingLevel.DEBUG.ordinal()] = 2;
            iArr[LoggingLevel.INFO.ordinal()] = 3;
            iArr[LoggingLevel.WARN.ordinal()] = 4;
            iArr[LoggingLevel.ERROR.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public JavaLogger(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.jLogger = java.util.logging.Logger.getLogger(tag);
    }

    public static Level getJLevel(LoggingLevel loggingLevel) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[loggingLevel.ordinal()];
        if (i2 == 1) {
            Level FINEST = Level.FINEST;
            Intrinsics.checkNotNullExpressionValue(FINEST, "FINEST");
            return FINEST;
        }
        if (i2 == 2) {
            Level FINE = Level.FINE;
            Intrinsics.checkNotNullExpressionValue(FINE, "FINE");
            return FINE;
        }
        if (i2 == 3) {
            Level INFO = Level.INFO;
            Intrinsics.checkNotNullExpressionValue(INFO, "INFO");
            return INFO;
        }
        if (i2 == 4) {
            Level WARNING = Level.WARNING;
            Intrinsics.checkNotNullExpressionValue(WARNING, "WARNING");
            return WARNING;
        }
        if (i2 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        Level SEVERE = Level.SEVERE;
        Intrinsics.checkNotNullExpressionValue(SEVERE, "SEVERE");
        return SEVERE;
    }

    @Override // io.rsocket.kotlin.logging.Logger
    public final boolean isLoggable(LoggingLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return this.jLogger.isLoggable(getJLevel(level));
    }

    @Override // io.rsocket.kotlin.logging.Logger
    public final void rawLog(LoggingLevel level, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(level, "level");
        LogRecord logRecord = new LogRecord(getJLevel(level), String.valueOf(str));
        logRecord.setLoggerName(this.tag);
        logRecord.setSourceClassName(null);
        logRecord.setSourceMethodName(null);
        logRecord.setThrown(th);
        this.jLogger.log(logRecord);
    }
}
