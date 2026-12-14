package aws.smithy.kotlin.runtime.telemetry.logging;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Logger {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/logging/Logger$Companion;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "Laws/smithy/kotlin/runtime/telemetry/logging/Logger;", "getNone", "()Laws/smithy/kotlin/runtime/telemetry/logging/Logger;", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Logger None = new AbstractLogger() { // from class: aws.smithy.kotlin.runtime.telemetry.logging.Logger$Companion$None$1
        };

        private Companion() {
        }

        public static Logger getNone() {
            return None;
        }
    }

    static /* synthetic */ void debug$default(Logger logger, Throwable th, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        logger.debug(th, function0);
    }

    static /* synthetic */ void error$default(Logger logger, Throwable th, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        logger.error(th, function0);
    }

    static /* synthetic */ void info$default(Logger logger, Throwable th, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        logger.info(th, function0);
    }

    static /* synthetic */ void trace$default(Logger logger, Throwable th, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trace");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        logger.trace(th, function0);
    }

    static /* synthetic */ void warn$default(Logger logger, Throwable th, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        logger.warn(th, function0);
    }

    LogRecordBuilder atLevel(LogLevel logLevel);

    void debug(Throwable th, Function0<String> function0);

    void error(Throwable th, Function0<String> function0);

    void info(Throwable th, Function0<String> function0);

    boolean isEnabledFor(LogLevel logLevel);

    void trace(Throwable th, Function0<String> function0);

    void warn(Throwable th, Function0<String> function0);
}
