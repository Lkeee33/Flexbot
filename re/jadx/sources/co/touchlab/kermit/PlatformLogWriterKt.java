package co.touchlab.kermit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformLogWriter.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class PlatformLogWriterKt {
    public static final LogWriter platformLogWriter(MessageStringFormatter messageStringFormatter) {
        Intrinsics.checkNotNullParameter(messageStringFormatter, "messageStringFormatter");
        return new LogcatWriter(messageStringFormatter);
    }

    public static /* synthetic */ LogWriter platformLogWriter$default(MessageStringFormatter messageStringFormatter, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            messageStringFormatter = DefaultFormatter.INSTANCE;
        }
        return platformLogWriter(messageStringFormatter);
    }
}
