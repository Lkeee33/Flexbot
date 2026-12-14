package com.iloq.lock.communication.sdk.a.e;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.a.e.IloqLockCommunicationSdkInitializerKt[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.a.e.IloqLockCommunicationSdkInitializerKt[]) from 0x008d: INVOKE (r0v1 com.iloq.lock.communication.sdk.a.e.IloqLockCommunicationSdkInitializerKt[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/IloqLockCommunicationSdkInitializerKt;", "", "<init>", "(Ljava/lang/String;I)V", "readNfcDeviceInfo", "IloqLockCommunicationSdkApi", "openLock", "getNfcDeviceType", "e1", "KeyData", "getKeyPacket", "getKeyId", "getIloqLockCommunicationSdkInstance", "IloqLockCommunicationSdkInitializerKt", "getLogicalKeyId", "isKeyExpired", "component1"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IloqLockCommunicationSdkInitializerKt {
    OpenOk,
    OpenFailed,
    OpenFailedTimeRestrictionsExceeded,
    OnlineCheckFailedInvalidKeyPacket,
    OnlineCheckFailedConnectionFailure,
    OpenFailedWeekCalendarNotYetValid,
    OpenFailedWeekCalendarNotAnymoreValid,
    OpenFailedKeyInBlockList,
    OpenFailedKeyGroupNotAllowed,
    OpenFailedKeyNotValid,
    OpenFailedEmptyLock,
    OpenFailedTimeRestrictionsExceedStartOrEndTimeNotValid,
    OpenFailedNoValidAccessRights;

    static {
        EnumEntriesKt.enumEntries(iloqLockCommunicationSdkInitializerKtArr);
    }

    private IloqLockCommunicationSdkInitializerKt() {
        super(str, i);
    }

    public static IloqLockCommunicationSdkInitializerKt valueOf(String str) {
        return (IloqLockCommunicationSdkInitializerKt) Enum.valueOf(IloqLockCommunicationSdkInitializerKt.class, str);
    }

    public static IloqLockCommunicationSdkInitializerKt[] values() {
        return (IloqLockCommunicationSdkInitializerKt[]) component2.clone();
    }
}
