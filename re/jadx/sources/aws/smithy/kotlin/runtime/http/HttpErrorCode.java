package aws.smithy.kotlin.runtime.http;

import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: HttpException.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Laws/smithy/kotlin/runtime/http/HttpErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "CONNECT_TIMEOUT", "CONNECTION_ACQUIRE_TIMEOUT", "TLS_NEGOTIATION_TIMEOUT", "TLS_NEGOTIATION_ERROR", "CONNECTION_CLOSED", "SOCKET_TIMEOUT", "PROTOCOL_NEGOTIATION_ERROR", "SDK_UNKNOWN", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum HttpErrorCode {
    CONNECT_TIMEOUT,
    CONNECTION_ACQUIRE_TIMEOUT,
    TLS_NEGOTIATION_TIMEOUT,
    TLS_NEGOTIATION_ERROR,
    CONNECTION_CLOSED,
    SOCKET_TIMEOUT,
    PROTOCOL_NEGOTIATION_ERROR,
    SDK_UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<HttpErrorCode> getEntries() {
        return $ENTRIES;
    }
}
