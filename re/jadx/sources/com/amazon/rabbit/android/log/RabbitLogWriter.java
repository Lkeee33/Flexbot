package com.amazon.rabbit.android.log;

import com.amazon.lastmile.mobile.logging.LogWriter;
import com.amazon.lastmile.mobile.logging.Severity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitLogWriter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/log/RabbitLogWriter;", "Lcom/amazon/lastmile/mobile/logging/LogWriter;", "<init>", "()V", "write", "", "severity", "Lcom/amazon/lastmile/mobile/logging/Severity;", "throwable", "", "tag", "", "message", "RabbitLogging-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitLogWriter implements LogWriter {

    /* JADX INFO: compiled from: RabbitLogWriter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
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
                RLog.i(tag, message, throwable);
                return;
            case 4:
                RLog.w(tag, message, throwable);
                return;
            case 5:
                RLog.e(tag, message, throwable);
                return;
            case 6:
                RLog.wtf(tag, message, throwable);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
