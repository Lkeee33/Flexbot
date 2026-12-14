package com.amazon.lastmile.mobile.logging;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.common.callercontext.ContextChain;
import defpackage.MetricSchema$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0011\u0010\u000f\u001a\u00020\u0000\"\u0006\b\u0000\u0010\u0010\u0018\u0001H\u0086\bJ,\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003J8\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0086\bø\u0001\u0000J/\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0086\bJ0\u0010\u0019\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0086\bø\u0001\u0000J0\u0010\u001a\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0086\bø\u0001\u0000J0\u0010\u001b\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0086\bø\u0001\u0000J0\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0086\bø\u0001\u0000J0\u0010\u001d\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0086\bø\u0001\u0000J0\u0010\u001e\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0086\bø\u0001\u0000J'\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0086\bJ'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0086\bJ'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0086\bJ'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0086\bJ'\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0086\bJ'\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0086\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"Lcom/amazon/lastmile/mobile/logging/Logger;", "", "tag", "", "minSeverity", "Lcom/amazon/lastmile/mobile/logging/Severity;", "writer", "Lcom/amazon/lastmile/mobile/logging/LogWriter;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/mobile/logging/Severity;Lcom/amazon/lastmile/mobile/logging/LogWriter;)V", "getTag", "()Ljava/lang/String;", "getMinSeverity", "()Lcom/amazon/lastmile/mobile/logging/Severity;", "withMinSeverity", "withTag", ExifInterface.GPS_DIRECTION_TRUE, "write", "", "severity", "throwable", "", "message", "log", "Lkotlin/Function0;", "v", "d", ContextChain.TAG_INFRA, "w", "e", "f", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Logger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile LogWriter platformWriter = PlatformLogWriterKt.platformLogWriter();
    private final Severity minSeverity;
    private final String tag;
    private final LogWriter writer;

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\n\u001a\u00020\u000b\"\u0006\b\u0000\u0010\f\u0018\u00012\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086\bJ#\u0010\n\u001a\u00020\u000b\"\u0006\b\u0000\u0010\f\u0018\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/logging/Logger$Companion;", "", "<init>", "()V", "platformWriter", "Lcom/amazon/lastmile/mobile/logging/LogWriter;", "getPlatformWriter", "()Lcom/amazon/lastmile/mobile/logging/LogWriter;", "setPlatformWriter", "(Lcom/amazon/lastmile/mobile/logging/LogWriter;)V", "withTag", "Lcom/amazon/lastmile/mobile/logging/Logger;", ExifInterface.GPS_DIRECTION_TRUE, "minSeverity", "Lcom/amazon/lastmile/mobile/logging/Severity;", "writer", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Logger withTag$default(Companion companion, Severity severity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                severity = Severity.Verbose;
            }
            Severity minSeverity = severity;
            Intrinsics.checkNotNullParameter(minSeverity, "minSeverity");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            return new Logger(MetricSchema$$ExternalSyntheticOutline0.m(Object.class), minSeverity, null, 4, null);
        }

        public static /* synthetic */ Logger withTag$default(Companion companion, Severity minSeverity, LogWriter writer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                minSeverity = Severity.Verbose;
            }
            Intrinsics.checkNotNullParameter(minSeverity, "minSeverity");
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            return new Logger(MetricSchema$$ExternalSyntheticOutline0.m(Object.class), minSeverity, writer);
        }

        public final LogWriter getPlatformWriter() {
            return Logger.platformWriter;
        }

        public final void setPlatformWriter(LogWriter logWriter) {
            Intrinsics.checkNotNullParameter(logWriter, "<set-?>");
            Logger.platformWriter = logWriter;
        }

        public final /* synthetic */ <T> Logger withTag(Severity minSeverity) {
            Intrinsics.checkNotNullParameter(minSeverity, "minSeverity");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            return new Logger(MetricSchema$$ExternalSyntheticOutline0.m(Object.class), minSeverity, null, 4, null);
        }

        public final /* synthetic */ <T> Logger withTag(Severity minSeverity, LogWriter writer) {
            Intrinsics.checkNotNullParameter(minSeverity, "minSeverity");
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            return new Logger(MetricSchema$$ExternalSyntheticOutline0.m(Object.class), minSeverity, writer);
        }
    }

    public Logger(String tag, Severity minSeverity, LogWriter logWriter) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(minSeverity, "minSeverity");
        this.tag = tag;
        this.minSeverity = minSeverity;
        this.writer = logWriter;
    }

    public /* synthetic */ Logger(String str, Severity severity, LogWriter logWriter, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? Severity.Verbose : severity, (i2 & 4) != 0 ? null : logWriter);
    }

    public static /* synthetic */ void d$default(Logger logger, String message, Throwable th, String tag, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Debug;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, message);
        }
    }

    public static /* synthetic */ void d$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Debug;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, (String) message.invoke());
        }
    }

    public static /* synthetic */ void e$default(Logger logger, String message, Throwable th, String tag, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Error;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, message);
        }
    }

    public static /* synthetic */ void e$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Error;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, (String) message.invoke());
        }
    }

    public static /* synthetic */ void f$default(Logger logger, String message, Throwable th, String tag, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Fatal;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, message);
        }
    }

    public static /* synthetic */ void f$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Fatal;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, (String) message.invoke());
        }
    }

    public static /* synthetic */ void i$default(Logger logger, String message, Throwable th, String tag, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Info;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, message);
        }
    }

    public static /* synthetic */ void i$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Info;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, (String) message.invoke());
        }
    }

    public static /* synthetic */ void log$default(Logger logger, Severity severity, Throwable th, String tag, String message, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, message);
        }
    }

    public static /* synthetic */ void log$default(Logger logger, Severity severity, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, (String) message.invoke());
        }
    }

    public static /* synthetic */ void v$default(Logger logger, String message, Throwable th, String tag, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Verbose;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, message);
        }
    }

    public static /* synthetic */ void v$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Verbose;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, (String) message.invoke());
        }
    }

    public static /* synthetic */ void w$default(Logger logger, String message, Throwable th, String tag, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, message);
        }
    }

    public static /* synthetic */ void w$default(Logger logger, Throwable th, String tag, Function0 message, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            tag = logger.getTag();
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, th, tag, (String) message.invoke());
        }
    }

    public static /* synthetic */ void write$default(Logger logger, Severity severity, Throwable th, String str, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            str = logger.tag;
        }
        logger.write(severity, th, str, str2);
    }

    public final void d(String message, Throwable throwable, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Debug;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message);
        }
    }

    public final void d(Throwable throwable, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Debug;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message.invoke());
        }
    }

    public final void e(String message, Throwable throwable, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Error;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message);
        }
    }

    public final void e(Throwable throwable, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Error;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message.invoke());
        }
    }

    public final void f(String message, Throwable throwable, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Fatal;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message);
        }
    }

    public final void f(Throwable throwable, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Fatal;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message.invoke());
        }
    }

    public final Severity getMinSeverity() {
        return this.minSeverity;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void i(String message, Throwable throwable, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Info;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message);
        }
    }

    public final void i(Throwable throwable, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Info;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message.invoke());
        }
    }

    public final void log(Severity severity, Throwable throwable, String tag, String message) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message);
        }
    }

    public final void log(Severity severity, Throwable throwable, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message.invoke());
        }
    }

    public final void v(String message, Throwable throwable, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Verbose;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message);
        }
    }

    public final void v(Throwable throwable, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Verbose;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message.invoke());
        }
    }

    public final void w(String message, Throwable throwable, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Severity severity = Severity.Warn;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message);
        }
    }

    public final void w(Throwable throwable, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Severity severity = Severity.Warn;
        if (getMinSeverity().compareTo(severity) <= 0) {
            write(severity, throwable, tag, message.invoke());
        }
    }

    public final Logger withMinSeverity(Severity minSeverity) {
        Intrinsics.checkNotNullParameter(minSeverity, "minSeverity");
        return new Logger(this.tag, minSeverity, this.writer);
    }

    public final /* synthetic */ <T> Logger withTag() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return withTag(simpleName);
    }

    public final Logger withTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new Logger(tag, this.minSeverity, this.writer);
    }

    public final void write(Severity severity, Throwable throwable, String tag, String message) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogWriter logWriter = this.writer;
        if (logWriter == null) {
            logWriter = platformWriter;
        }
        logWriter.write(severity, throwable, tag, message);
    }
}
