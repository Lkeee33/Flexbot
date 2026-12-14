package co.touchlab.kermit;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes22.dex */
public class Logger extends BaseLogger {
    public static final Companion Companion = new Companion(0);
    public final String tag;

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/touchlab/kermit/Logger$Companion;", "Lco/touchlab/kermit/Logger;", "<init>", "()V", "kermit_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends Logger {
        private Companion() {
            super(KermitConfigKt.mutableLoggerConfigInit(CollectionsKt__CollectionsJVMKt.listOf(PlatformLogWriterKt.platformLogWriter$default(null, 1, null))), "");
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static void a$default(Companion companion, String tag, Throwable th, Function0 message, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                th = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            MutableLoggerConfig mutableLoggerConfig = companion.config;
            Severity minSeverity = mutableLoggerConfig.getMinSeverity();
            Severity severity = Severity.Assert;
            if (minSeverity.compareTo(severity) <= 0) {
                String str = (String) message.invoke();
                if (mutableLoggerConfig.getMinSeverity().compareTo(severity) <= 0) {
                    companion.processLog(severity, tag, str, th);
                }
            }
        }

        public static void d$default(Companion companion, String tag, Throwable th, Function0 message, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                th = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            MutableLoggerConfig mutableLoggerConfig = companion.config;
            Severity minSeverity = mutableLoggerConfig.getMinSeverity();
            Severity severity = Severity.Debug;
            if (minSeverity.compareTo(severity) <= 0) {
                String str = (String) message.invoke();
                if (mutableLoggerConfig.getMinSeverity().compareTo(severity) <= 0) {
                    companion.processLog(severity, tag, str, th);
                }
            }
        }

        public static /* synthetic */ void e$default(Companion companion, String str, Throwable th, Function0 function0, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                th = null;
            }
            companion.e(str, th, function0);
        }

        public static void i$default(Companion companion, String tag, Throwable th, Function0 message, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                th = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            MutableLoggerConfig mutableLoggerConfig = companion.config;
            Severity minSeverity = mutableLoggerConfig.getMinSeverity();
            Severity severity = Severity.Info;
            if (minSeverity.compareTo(severity) <= 0) {
                String str = (String) message.invoke();
                if (mutableLoggerConfig.getMinSeverity().compareTo(severity) <= 0) {
                    companion.processLog(severity, tag, str, th);
                }
            }
        }

        public static void v$default(Companion companion, String tag, Throwable th, Function0 message, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                th = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            MutableLoggerConfig mutableLoggerConfig = companion.config;
            Severity minSeverity = mutableLoggerConfig.getMinSeverity();
            Severity severity = Severity.Verbose;
            if (minSeverity.compareTo(severity) <= 0) {
                String str = (String) message.invoke();
                if (mutableLoggerConfig.getMinSeverity().compareTo(severity) <= 0) {
                    companion.processLog(severity, tag, str, th);
                }
            }
        }

        public static void w$default(Companion companion, String tag, Throwable th, Function0 message, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                th = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            MutableLoggerConfig mutableLoggerConfig = companion.config;
            Severity minSeverity = mutableLoggerConfig.getMinSeverity();
            Severity severity = Severity.Warn;
            if (minSeverity.compareTo(severity) <= 0) {
                String str = (String) message.invoke();
                if (mutableLoggerConfig.getMinSeverity().compareTo(severity) <= 0) {
                    companion.processLog(severity, tag, str, th);
                }
            }
        }

        public final void e(String tag, Throwable th, Function0<String> message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            MutableLoggerConfig mutableLoggerConfig = this.config;
            Severity minSeverity = mutableLoggerConfig.getMinSeverity();
            Severity severity = Severity.Error;
            if (minSeverity.compareTo(severity) <= 0) {
                String strInvoke = message.invoke();
                if (mutableLoggerConfig.getMinSeverity().compareTo(severity) <= 0) {
                    processLog(severity, tag, strInvoke, th);
                }
            }
        }

        @Override // co.touchlab.kermit.Logger
        public final String getTag() {
            return DefaultsJVMKt.getDefaultTag();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Logger(MutableLoggerConfig config, String tag) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
    }

    public static void a$default(Logger logger, String messageString, Throwable th, String tag, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: a");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(messageString, "messageString");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Assert;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, messageString, th);
        }
    }

    public static void a$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: a");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Assert;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, (String) message.invoke(), th);
        }
    }

    public static void d$default(Logger logger, String messageString, Throwable th, String tag, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(messageString, "messageString");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Debug;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, messageString, th);
        }
    }

    public static void d$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Debug;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, (String) message.invoke(), th);
        }
    }

    public static void e$default(Logger logger, String messageString, Throwable th, String tag, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(messageString, "messageString");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Error;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, messageString, th);
        }
    }

    public static void e$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Error;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, (String) message.invoke(), th);
        }
    }

    public static void i$default(Logger logger, String messageString, Throwable th, String tag, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(messageString, "messageString");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Info;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, messageString, th);
        }
    }

    public static void i$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Info;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, (String) message.invoke(), th);
        }
    }

    public static void v$default(Logger logger, String messageString, Throwable th, String tag, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: v");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(messageString, "messageString");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Verbose;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, messageString, th);
        }
    }

    public static void v$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: v");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Verbose;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, (String) message.invoke(), th);
        }
    }

    public static void w$default(Logger logger, String messageString, Throwable th, String tag, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(messageString, "messageString");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Warn;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, messageString, th);
        }
    }

    public static void w$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Warn;
        if (logger.config.getMinSeverity().compareTo(severity) <= 0) {
            logger.processLog(severity, tag, (String) message.invoke(), th);
        }
    }

    public String getTag() {
        return this.tag;
    }

    public final Logger withTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new Logger(this.config, tag);
    }
}
