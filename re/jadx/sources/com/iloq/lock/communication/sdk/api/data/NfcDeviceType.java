package com.iloq.lock.communication.sdk.api.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.api.data.NfcDeviceType[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.api.data.NfcDeviceType[]) from 0x002e: INVOKE (r0v1 com.iloq.lock.communication.sdk.api.data.NfcDeviceType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceType;", "", "<init>", "(Ljava/lang/String;I)V", "NFC_LOCK", "NFC_READER", "K5_KEY", "K55S_2_KEY"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NfcDeviceType {
    NFC_LOCK,
    NFC_READER,
    K5_KEY,
    K55S_2_KEY;

    private static final /* synthetic */ EnumEntries IloqLockCommunicationSdkApi;

    static {
        IloqLockCommunicationSdkApi = EnumEntriesKt.enumEntries(nfcDeviceTypeArr);
    }

    private NfcDeviceType() {
        super(str, i);
    }

    public static EnumEntries<NfcDeviceType> getEntries() {
        return IloqLockCommunicationSdkApi;
    }

    public static NfcDeviceType valueOf(String str) {
        return (NfcDeviceType) Enum.valueOf(NfcDeviceType.class, str);
    }

    public static NfcDeviceType[] values() {
        return (NfcDeviceType[]) getNfcDeviceType.clone();
    }
}
