package com.amplifyframework.logging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes18.dex */
final class JavaLogger implements Logger {
    private static boolean isEnabled = true;
    private final String namespace;
    private final LogLevel threshold;

    public JavaLogger(@NonNull String str, @NonNull LogLevel logLevel) {
        Objects.requireNonNull(logLevel);
        this.threshold = logLevel;
        Objects.requireNonNull(str);
        this.namespace = str;
    }

    private void log(@NonNull LogLevel logLevel, @Nullable String str) {
        log(logLevel, str, null);
    }

    private void log(@NonNull LogLevel logLevel, @Nullable String str, @Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(logLevel);
        sb.append("/");
        StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, this.namespace, ": ", str);
        if (th != null) {
            sb.append("\n");
            sb.append(th);
        }
        System.out.println(sb.toString());
    }

    public static void setIsEnabled(boolean z2) {
        isEnabled = z2;
    }

    private boolean shouldNotLogMessage(LogLevel logLevel) {
        return !isEnabled || this.threshold.above(logLevel);
    }

    @Override // com.amplifyframework.logging.Logger
    public void debug(@Nullable String str) {
        LogLevel logLevel = LogLevel.DEBUG;
        if (shouldNotLogMessage(logLevel)) {
            return;
        }
        log(logLevel, str);
    }

    @Override // com.amplifyframework.logging.Logger
    public void error(@Nullable String str) {
        LogLevel logLevel = LogLevel.ERROR;
        if (shouldNotLogMessage(logLevel)) {
            return;
        }
        log(logLevel, str);
    }

    @Override // com.amplifyframework.logging.Logger
    public void error(@Nullable String str, @Nullable Throwable th) {
        LogLevel logLevel = LogLevel.ERROR;
        if (shouldNotLogMessage(logLevel)) {
            return;
        }
        log(logLevel, str, th);
    }

    @Override // com.amplifyframework.logging.Logger
    @NonNull
    public String getNamespace() {
        return this.namespace;
    }

    @Override // com.amplifyframework.logging.Logger
    @NonNull
    public LogLevel getThresholdLevel() {
        return this.threshold;
    }

    @Override // com.amplifyframework.logging.Logger
    public void info(@Nullable String str) {
        LogLevel logLevel = LogLevel.INFO;
        if (shouldNotLogMessage(logLevel)) {
            return;
        }
        log(logLevel, str);
    }

    @Override // com.amplifyframework.logging.Logger
    public void verbose(@Nullable String str) {
        LogLevel logLevel = LogLevel.VERBOSE;
        if (shouldNotLogMessage(logLevel)) {
            return;
        }
        log(logLevel, str);
    }

    @Override // com.amplifyframework.logging.Logger
    public void warn(@Nullable String str) {
        LogLevel logLevel = LogLevel.WARN;
        if (shouldNotLogMessage(logLevel)) {
            return;
        }
        log(logLevel, str);
    }

    @Override // com.amplifyframework.logging.Logger
    public void warn(@Nullable String str, @Nullable Throwable th) {
        LogLevel logLevel = LogLevel.WARN;
        if (shouldNotLogMessage(logLevel)) {
            return;
        }
        log(logLevel, str, th);
    }
}
