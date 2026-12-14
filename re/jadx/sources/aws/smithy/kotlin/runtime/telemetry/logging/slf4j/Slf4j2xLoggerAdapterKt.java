package aws.smithy.kotlin.runtime.telemetry.logging.slf4j;

import aws.smithy.kotlin.runtime.telemetry.logging.LogLevel;
import kotlin.NoWhenBranchMatchedException;
import org.slf4j.event.Level;

/* JADX INFO: compiled from: Slf4j2xLoggerAdapter.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Slf4j2xLoggerAdapterKt {

    /* JADX INFO: compiled from: Slf4j2xLoggerAdapter.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.Error.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.Warning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.Info.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.Debug.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.Trace.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Level getSlf4jLevel(LogLevel logLevel) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i2 == 1) {
            return Level.ERROR;
        }
        if (i2 == 2) {
            return Level.WARN;
        }
        if (i2 == 3) {
            return Level.INFO;
        }
        if (i2 == 4) {
            return Level.DEBUG;
        }
        if (i2 == 5) {
            return Level.TRACE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
