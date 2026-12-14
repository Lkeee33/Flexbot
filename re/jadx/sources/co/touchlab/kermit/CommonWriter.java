package co.touchlab.kermit;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonWriter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/touchlab/kermit/CommonWriter;", "Lco/touchlab/kermit/LogWriter;", "kermit-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CommonWriter extends LogWriter {
    public final MessageStringFormatter messageStringFormatter;

    public CommonWriter() {
        this(DefaultFormatter.INSTANCE);
    }

    public CommonWriter(MessageStringFormatter messageStringFormatter) {
        Intrinsics.checkNotNullParameter(messageStringFormatter, "messageStringFormatter");
        this.messageStringFormatter = messageStringFormatter;
    }

    @Override // co.touchlab.kermit.LogWriter
    public final void log(Severity severity, String message, String tag, Throwable th) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        System.out.println((Object) this.messageStringFormatter.mo10534formatMessageSNKSsE8(severity, Tag.m10545constructorimpl(tag), Message.m10537constructorimpl(message)));
        if (th != null) {
            th.printStackTrace();
        }
    }
}
