package com.iloq.lock.communication.sdk.a.e;

import com.google.common.base.Ascii;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import net.sf.scuba.smartcards.ISOFileInfo;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.a.e.getNfcDeviceType[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.a.e.getNfcDeviceType[]) from 0x0042: INVOKE (r0v1 com.iloq.lock.communication.sdk.a.e.getNfcDeviceType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0005\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\nj\u0002\b\rj\u0002\b\b"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/getNfcDeviceType;", "", "", "p0", "<init>", "(Ljava/lang/String;IB)V", "KeyData", "B", "getNfcDeviceType", "()B", "readNfcDeviceInfo", "IloqLockCommunicationSdkApi", "openLock", "e1"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class getNfcDeviceType {
    KeyPacket((byte) -122),
    ProgrammingPacket((byte) -126),
    OnlineCheckPacket(ISOFileInfo.FCI_EXT),
    SingleLog(ISOFileInfo.PROP_INFO),
    AckMessage(Ascii.EM);


    /* JADX INFO: renamed from: KeyData, reason: from kotlin metadata */
    private final byte readNfcDeviceInfo;

    static {
        EnumEntriesKt.enumEntries(getnfcdevicetypeArr);
    }

    private getNfcDeviceType(byte b2) {
        super(str, i);
        this.readNfcDeviceInfo = b2;
    }

    public static getNfcDeviceType valueOf(String str) {
        return (getNfcDeviceType) Enum.valueOf(getNfcDeviceType.class, str);
    }

    public static getNfcDeviceType[] values() {
        return (getNfcDeviceType[]) getIloqLockCommunicationSdkInstance.clone();
    }

    /* JADX INFO: renamed from: getNfcDeviceType, reason: from getter */
    public final byte getReadNfcDeviceInfo() {
        return this.readNfcDeviceInfo;
    }
}
