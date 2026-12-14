package com.iloq.sdk.plus.api.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.sdk.plus.api.data.KeyUpdateFailureReason[], still in use, count: 1, list:
  (r0v1 com.iloq.sdk.plus.api.data.KeyUpdateFailureReason[]) from 0x004c: INVOKE (r0v1 com.iloq.sdk.plus.api.data.KeyUpdateFailureReason[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/iloq/sdk/plus/api/data/KeyUpdateFailureReason;", "", "NfcDeviceNotProvided", "NetworkNotAvailable", "ConnectionSuspended", "ProgrammedStatusMemoryFull", "ProgrammedStatusGeneralFail", "FactoryStateKey", "NotAuthenticated", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KeyUpdateFailureReason {
    NfcDeviceNotProvided,
    NetworkNotAvailable,
    ConnectionSuspended,
    ProgrammedStatusMemoryFull,
    ProgrammedStatusGeneralFail,
    FactoryStateKey,
    NotAuthenticated;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f3360b;

    static {
        f3360b = EnumEntriesKt.enumEntries(keyUpdateFailureReasonArr);
    }

    public KeyUpdateFailureReason() {
        super(str, i);
    }

    public static EnumEntries<KeyUpdateFailureReason> getEntries() {
        return f3360b;
    }

    public static KeyUpdateFailureReason valueOf(String str) {
        return (KeyUpdateFailureReason) Enum.valueOf(KeyUpdateFailureReason.class, str);
    }

    public static KeyUpdateFailureReason[] values() {
        return (KeyUpdateFailureReason[]) f3359a.clone();
    }
}
