package com.amazon.lastmile.mobile.logging;

import android.util.Log;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformLogWriter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"platformLogWriter", "Lcom/amazon/lastmile/mobile/logging/LogWriter;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PlatformLogWriterKt {
    public static final LogWriter platformLogWriter() {
        return new LogWriter() { // from class: com.amazon.lastmile.mobile.logging.PlatformLogWriterKt.platformLogWriter.1

            /* JADX INFO: renamed from: com.amazon.lastmile.mobile.logging.PlatformLogWriterKt$platformLogWriter$1$WhenMappings */
            /* JADX INFO: compiled from: PlatformLogWriter.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Severity.values().length];
                    try {
                        iArr[Severity.Verbose.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Severity.Debug.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Severity.Info.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Severity.Warn.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[Severity.Error.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[Severity.Fatal.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.amazon.lastmile.mobile.logging.LogWriter
            public void write(Severity severity, Throwable throwable, String tag, String message) {
                Intrinsics.checkNotNullParameter(severity, "severity");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                switch (WhenMappings.$EnumSwitchMapping$0[severity.ordinal()]) {
                    case 1:
                    case 2:
                        return;
                    case 3:
                        Log.i(tag, message, throwable);
                        return;
                    case 4:
                        Log.w(tag, message, throwable);
                        return;
                    case 5:
                        Log.e(tag, message, throwable);
                        return;
                    case 6:
                        Log.wtf(tag, message, throwable);
                        return;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        };
    }
}
