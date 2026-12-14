package co.touchlab.kermit;

import kotlin.Metadata;

/* JADX INFO: compiled from: MessageStringFormatter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/touchlab/kermit/DefaultFormatter;", "Lco/touchlab/kermit/MessageStringFormatter;", "<init>", "()V", "kermit-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultFormatter implements MessageStringFormatter {
    public static final DefaultFormatter INSTANCE = new DefaultFormatter();

    private DefaultFormatter() {
    }

    @Override // co.touchlab.kermit.MessageStringFormatter
    /* JADX INFO: renamed from: formatMessage-SNKSsE8, reason: not valid java name */
    public final String mo10534formatMessageSNKSsE8(Severity severity, String str, String str2) {
        return MessageStringFormatter.DefaultImpls.m10542formatMessageSNKSsE8(this, severity, str, str2);
    }

    @Override // co.touchlab.kermit.MessageStringFormatter
    public final String formatSeverity(Severity severity) {
        return MessageStringFormatter.DefaultImpls.formatSeverity(this, severity);
    }

    @Override // co.touchlab.kermit.MessageStringFormatter
    /* JADX INFO: renamed from: formatTag-ntQDErM, reason: not valid java name */
    public final String mo10535formatTagntQDErM(String str) {
        return MessageStringFormatter.DefaultImpls.m10543formatTagntQDErM(this, str);
    }
}
