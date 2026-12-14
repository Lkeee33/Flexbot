package com.iloq.sdk.plus.api.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v24 com.iloq.sdk.plus.api.data.LockOpenFailureReason[], still in use, count: 1, list:
  (r0v24 com.iloq.sdk.plus.api.data.LockOpenFailureReason[]) from 0x0130: INVOKE (r0v24 com.iloq.sdk.plus.api.data.LockOpenFailureReason[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/iloq/sdk/plus/api/data/LockOpenFailureReason;", "", "GeneralFailure", "ReaderPinRequired", "ReaderStatusNotAvailable", "TimeRestrictionsExceeded", "OnlineCheckFailedInvalidKeyPacket", "OnlineCheckFailedConnectionFailure", "TimeChanged", "NoKeys", "NoAccess", "KeyExpired", "CredentialSyncRunning", "ConnectionFailure", "LockGroupChanged", "EmptyLock", "KeyGroupNotAllowed", "KeyInBlockList", "KeyNotValid", "NoValidAccessRights", "TimeRestrictionsExceedStartOrEndTimeNotValid", "WeekCalendarNotAnymoreValid", "WeekCalendarNotYetValid", "DeviceTypeNotSupported", "LockSwVersionNotSupported", "LockNotSupported", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LockOpenFailureReason {
    GeneralFailure,
    ReaderPinRequired,
    ReaderStatusNotAvailable,
    TimeRestrictionsExceeded,
    OnlineCheckFailedInvalidKeyPacket,
    OnlineCheckFailedConnectionFailure,
    TimeChanged,
    NoKeys,
    NoAccess,
    KeyExpired,
    CredentialSyncRunning,
    ConnectionFailure,
    LockGroupChanged,
    EmptyLock,
    KeyGroupNotAllowed,
    KeyInBlockList,
    KeyNotValid,
    NoValidAccessRights,
    TimeRestrictionsExceedStartOrEndTimeNotValid,
    WeekCalendarNotAnymoreValid,
    WeekCalendarNotYetValid,
    DeviceTypeNotSupported,
    LockSwVersionNotSupported,
    LockNotSupported;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f3365b;

    static {
        f3365b = EnumEntriesKt.enumEntries(lockOpenFailureReasonArr);
    }

    public LockOpenFailureReason() {
        super(str, i);
    }

    public static EnumEntries<LockOpenFailureReason> getEntries() {
        return f3365b;
    }

    public static LockOpenFailureReason valueOf(String str) {
        return (LockOpenFailureReason) Enum.valueOf(LockOpenFailureReason.class, str);
    }

    public static LockOpenFailureReason[] values() {
        return (LockOpenFailureReason[]) f3364a.clone();
    }
}
