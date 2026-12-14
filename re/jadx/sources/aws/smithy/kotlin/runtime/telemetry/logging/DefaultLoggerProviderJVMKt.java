package aws.smithy.kotlin.runtime.telemetry.logging;

import aws.smithy.kotlin.runtime.telemetry.logging.slf4j.Slf4jLoggerProvider;

/* JADX INFO: compiled from: DefaultLoggerProviderJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DefaultLoggerProviderJVMKt {
    private static final LoggerProvider DefaultLoggerProvider = Slf4jLoggerProvider.INSTANCE;

    public static final LoggerProvider getDefaultLoggerProvider() {
        return DefaultLoggerProvider;
    }
}
