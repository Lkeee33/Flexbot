package co.touchlab.kermit;

import android.util.Log;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogcatWriter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/touchlab/kermit/LogcatWriter;", "Lco/touchlab/kermit/LogWriter;", "kermit-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogcatWriter extends LogWriter {
    public final MessageStringFormatter messageStringFormatter;
    public final CommonWriter testWriter;

    /* JADX INFO: compiled from: LogcatWriter.kt */
    public /* synthetic */ class WhenMappings {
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
                iArr[Severity.Assert.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LogcatWriter() {
        this(DefaultFormatter.INSTANCE);
    }

    public LogcatWriter(MessageStringFormatter messageStringFormatter) {
        Intrinsics.checkNotNullParameter(messageStringFormatter, "messageStringFormatter");
        this.messageStringFormatter = messageStringFormatter;
        this.testWriter = new CommonWriter(messageStringFormatter);
    }

    @Override // co.touchlab.kermit.LogWriter
    public final void log(Severity severity, String message, String tag, Throwable th) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strMo10534formatMessageSNKSsE8 = this.messageStringFormatter.mo10534formatMessageSNKSsE8(null, null, Message.m10537constructorimpl(message));
        try {
            if (th == null) {
                switch (WhenMappings.$EnumSwitchMapping$0[severity.ordinal()]) {
                    case 1:
                    case 2:
                        return;
                    case 3:
                        Log.i(tag, strMo10534formatMessageSNKSsE8);
                        return;
                    case 4:
                        Log.w(tag, strMo10534formatMessageSNKSsE8);
                        return;
                    case 5:
                        Log.e(tag, strMo10534formatMessageSNKSsE8);
                        return;
                    case 6:
                        Log.wtf(tag, strMo10534formatMessageSNKSsE8);
                        return;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            switch (WhenMappings.$EnumSwitchMapping$0[severity.ordinal()]) {
                case 1:
                case 2:
                    return;
                case 3:
                    Log.i(tag, strMo10534formatMessageSNKSsE8, th);
                    return;
                case 4:
                    Log.w(tag, strMo10534formatMessageSNKSsE8, th);
                    return;
                case 5:
                    Log.e(tag, strMo10534formatMessageSNKSsE8, th);
                    return;
                case 6:
                    Log.wtf(tag, strMo10534formatMessageSNKSsE8, th);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception unused) {
            this.testWriter.log(severity, message, tag, th);
        }
    }
}
