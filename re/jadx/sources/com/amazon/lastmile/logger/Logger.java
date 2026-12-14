package com.amazon.lastmile.logger;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.callercontext.ContextChain;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087@\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ+\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000eJ7\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"Lcom/amazon/lastmile/logger/Logger;", "", "defaultTag", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getDefaultTag$annotations", "()V", "v", "", "tag", "message", "Lkotlin/Function0;", "v-impl", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "d", "d-impl", ContextChain.TAG_INFRA, "i-impl", "w", "throwable", "", "w-impl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "e", "e-impl", "equals", "", "other", "hashCode", "", "toString", "Companion", "public"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class Logger {
    private static final String TAG_SEPARATOR = ": ";
    private static boolean isInitialized;
    private static String logTagPrefix;
    private final String defaultTag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object lock = new Object();
    private static LogLevel minimumLogLevel = LogLevel.VERBOSE;
    private static LoggingStrategy strategy = new DefaultLoggingStrategy();

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ&\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010!\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00060\u0001j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\t8@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000b8@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\r8@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a¨\u0006\""}, d2 = {"Lcom/amazon/lastmile/logger/Logger$Companion;", "", "<init>", "()V", "isInitialized", "", "lock", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "minimumLogLevel", "Lcom/amazon/lastmile/logger/LogLevel;", "logTagPrefix", "", "strategy", "Lcom/amazon/lastmile/logger/LoggingStrategy;", "TAG_SEPARATOR", "minLevel", "getMinLevel$annotations", "getMinLevel", "()Lcom/amazon/lastmile/logger/LogLevel;", "tagPrefix", "getTagPrefix$annotations", "getTagPrefix", "()Ljava/lang/String;", "loggingStrategy", "getLoggingStrategy$annotations", "getLoggingStrategy", "()Lcom/amazon/lastmile/logger/LoggingStrategy;", AttestationMetricValue.FLOW_RESET, "", "reset$public", "configure", "minLogLevel", "prefix", "logStrategy", "public"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void configure$default(Companion companion, LogLevel logLevel, String str, LoggingStrategy loggingStrategy, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                logLevel = companion.getMinLevel();
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            if ((i2 & 4) != 0) {
                loggingStrategy = Logger.strategy;
            }
            companion.configure(logLevel, str, loggingStrategy);
        }

        public static /* synthetic */ void getLoggingStrategy$annotations() {
        }

        public static /* synthetic */ void getMinLevel$annotations() {
        }

        public static /* synthetic */ void getTagPrefix$annotations() {
        }

        public final void configure(LogLevel minLogLevel, String prefix, LoggingStrategy logStrategy) {
            Intrinsics.checkNotNullParameter(minLogLevel, "minLogLevel");
            Intrinsics.checkNotNullParameter(logStrategy, "logStrategy");
            synchronized (Logger.lock) {
                try {
                    if (Logger.isInitialized) {
                        throw new IllegalStateException("Logger has already been configured. Configuration can only be set once at startup.");
                    }
                    if (prefix != null && StringsKt__StringsKt.isBlank(prefix)) {
                        throw new IllegalArgumentException("Prefix must not be blank if provided.");
                    }
                    Logger.minimumLogLevel = minLogLevel;
                    if (prefix != null) {
                        Logger.logTagPrefix = prefix.concat(Logger.TAG_SEPARATOR);
                    }
                    Logger.strategy = logStrategy;
                    Logger.isInitialized = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final LoggingStrategy getLoggingStrategy() {
            return Logger.strategy;
        }

        public final LogLevel getMinLevel() {
            return Logger.minimumLogLevel;
        }

        public final String getTagPrefix() {
            return Logger.logTagPrefix;
        }

        public final void reset$public() {
            synchronized (Logger.lock) {
                Logger.isInitialized = false;
                Logger.minimumLogLevel = LogLevel.VERBOSE;
                Logger.logTagPrefix = null;
                Logger.strategy = new DefaultLoggingStrategy();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private /* synthetic */ Logger(String str) {
        this.defaultTag = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Logger m13441boximpl(String str) {
        return new Logger(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m13442constructorimpl(String defaultTag) {
        Intrinsics.checkNotNullParameter(defaultTag, "defaultTag");
        return defaultTag;
    }

    /* JADX INFO: renamed from: d-impl, reason: not valid java name */
    public static final void m13443dimpl(String str, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.DEBUG;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, tag, message.invoke(), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: d-impl$default, reason: not valid java name */
    public static /* synthetic */ void m13444dimpl$default(String str, String str2, Function0 message, int i2, Object obj) {
        String tag = (i2 & 1) != 0 ? str : str2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.DEBUG;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, tag, (String) message.invoke(), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: e-impl, reason: not valid java name */
    public static final void m13445eimpl(String str, String tag, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.ERROR;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, tag, message.invoke(), th);
        }
    }

    /* JADX INFO: renamed from: e-impl$default, reason: not valid java name */
    public static /* synthetic */ void m13446eimpl$default(String tag, String str, Throwable th, Function0 message, int i2, Object obj) {
        if ((i2 & 1) == 0) {
            tag = str;
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.ERROR;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, tag, (String) message.invoke(), th);
        }
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m13447equalsimpl(String str, Object obj) {
        return (obj instanceof Logger) && Intrinsics.areEqual(str, ((Logger) obj).getDefaultTag());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m13448equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    public static /* synthetic */ void getDefaultTag$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m13449hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: i-impl, reason: not valid java name */
    public static final void m13450iimpl(String str, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.INFO;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, tag, message.invoke(), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: i-impl$default, reason: not valid java name */
    public static /* synthetic */ void m13451iimpl$default(String str, String str2, Function0 message, int i2, Object obj) {
        String tag = (i2 & 1) != 0 ? str : str2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.INFO;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, tag, (String) message.invoke(), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m13452toStringimpl(String str) {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Logger(defaultTag=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    /* JADX INFO: renamed from: v-impl, reason: not valid java name */
    public static final void m13453vimpl(String str, String tag, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.VERBOSE;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, tag, message.invoke(), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: v-impl$default, reason: not valid java name */
    public static /* synthetic */ void m13454vimpl$default(String str, String str2, Function0 message, int i2, Object obj) {
        String tag = (i2 & 1) != 0 ? str : str2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.VERBOSE;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, tag, (String) message.invoke(), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: w-impl, reason: not valid java name */
    public static final void m13455wimpl(String str, String tag, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.WARN;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, tag, message.invoke(), th);
        }
    }

    /* JADX INFO: renamed from: w-impl$default, reason: not valid java name */
    public static /* synthetic */ void m13456wimpl$default(String tag, String str, Throwable th, Function0 message, int i2, Object obj) {
        if ((i2 & 1) == 0) {
            tag = str;
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.WARN;
        int level = logLevel.getLevel();
        Companion companion = INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, tag, (String) message.invoke(), th);
        }
    }

    public boolean equals(Object other) {
        return m13447equalsimpl(this.defaultTag, other);
    }

    public int hashCode() {
        return m13449hashCodeimpl(this.defaultTag);
    }

    public String toString() {
        return m13452toStringimpl(this.defaultTag);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ String getDefaultTag() {
        return this.defaultTag;
    }
}
