package aws.smithy.kotlin.runtime.retries.policy;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RetryErrorType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/retries/policy/RetryErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "ServerSide", "ClientSide", "Throttling", "Transient", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum RetryErrorType {
    ServerSide,
    ClientSide,
    Throttling,
    Transient;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<RetryErrorType> getEntries() {
        return $ENTRIES;
    }
}
