package com.iloq.lock.communication.sdk.a.e;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.a.e.getLogicalKeyId[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.a.e.getLogicalKeyId[]) from 0x0024: INVOKE (r0v1 com.iloq.lock.communication.sdk.a.e.getLogicalKeyId[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/getLogicalKeyId;", "", "<init>", "(Ljava/lang/String;I)V", "getNfcDeviceType", "e1", "openLock"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class getLogicalKeyId {
    ONLINE_CHECK_OK,
    ONLINE_CHECK_FAILED_INVALID_KEY_PACKET,
    ONLINE_CHECK_FAILED_CONNECTION_FAILURE;

    static {
        EnumEntriesKt.enumEntries(getlogicalkeyidArr);
    }

    private getLogicalKeyId() {
        super(str, i);
    }

    public static getLogicalKeyId valueOf(String str) {
        return (getLogicalKeyId) Enum.valueOf(getLogicalKeyId.class, str);
    }

    public static getLogicalKeyId[] values() {
        return (getLogicalKeyId[]) IloqLockCommunicationSdkApi.clone();
    }
}
