package aws.smithy.kotlin.runtime.telemetry.logging.slf4j;

import aws.smithy.kotlin.runtime.telemetry.logging.Logger;
import aws.smithy.kotlin.runtime.telemetry.logging.LoggerProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;

/* JADX INFO: compiled from: Slf4jLoggerProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/logging/slf4j/Slf4jLoggerProvider;", "Laws/smithy/kotlin/runtime/telemetry/logging/LoggerProvider;", "<init>", "()V", "", "useSlf4j2x", "Z", "logging-slf4j2"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Slf4jLoggerProvider implements LoggerProvider {
    public static final Slf4jLoggerProvider INSTANCE = new Slf4jLoggerProvider();
    private static final boolean useSlf4j2x;

    static {
        boolean z2;
        try {
            LoggerFactory.getLogger("version_check").atLevel(Level.DEBUG);
            z2 = true;
        } catch (NoSuchMethodError unused) {
            LoggerFactory.getLogger((Class<?>) Slf4jLoggerProvider.class).warn("falling back to SLF4J 1.x compatible binding");
            z2 = false;
        }
        useSlf4j2x = z2;
    }

    private Slf4jLoggerProvider() {
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.LoggerProvider
    public final Logger getOrCreateLogger(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        org.slf4j.Logger logger = LoggerFactory.getLogger(name);
        if (useSlf4j2x) {
            Intrinsics.checkNotNull(logger);
            Intrinsics.checkNotNullParameter(logger, "logger");
            return new Slf4j2xLoggerAdapter(logger);
        }
        Intrinsics.checkNotNull(logger);
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new Slf4j1xLoggerAdapter(logger);
    }
}
