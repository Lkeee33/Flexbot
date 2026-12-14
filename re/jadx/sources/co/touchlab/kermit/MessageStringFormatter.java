package co.touchlab.kermit;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MessageStringFormatter.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface MessageStringFormatter {

    /* JADX INFO: compiled from: MessageStringFormatter.kt */
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: formatMessage-SNKSsE8, reason: not valid java name */
        public static String m10542formatMessageSNKSsE8(MessageStringFormatter messageStringFormatter, Severity severity, String str, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (severity == null && str == null) {
                return message;
            }
            StringBuilder sb = new StringBuilder();
            if (severity != null) {
                sb.append(messageStringFormatter.formatSeverity(severity));
                sb.append(" ");
            }
            if (str != null && str.length() > 0) {
                sb.append(messageStringFormatter.mo10535formatTagntQDErM(str));
                sb.append(" ");
            }
            sb.append(message);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public static String formatSeverity(MessageStringFormatter messageStringFormatter, Severity severity) {
            Intrinsics.checkNotNullParameter(severity, "severity");
            StringBuilder sb = new StringBuilder();
            sb.append(severity);
            sb.append(AbstractJsonLexerKt.COLON);
            return sb.toString();
        }

        /* JADX INFO: renamed from: formatTag-ntQDErM, reason: not valid java name */
        public static String m10543formatTagntQDErM(MessageStringFormatter messageStringFormatter, String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return "(" + tag + ')';
        }
    }

    /* JADX INFO: renamed from: formatMessage-SNKSsE8 */
    String mo10534formatMessageSNKSsE8(Severity severity, String str, String str2);

    String formatSeverity(Severity severity);

    /* JADX INFO: renamed from: formatTag-ntQDErM */
    String mo10535formatTagntQDErM(String str);
}
