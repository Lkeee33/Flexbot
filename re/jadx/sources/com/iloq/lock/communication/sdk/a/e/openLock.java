package com.iloq.lock.communication.sdk.a.e;

import com.iloq.mobile.keyupdater.IloqMobileKeyUpdaterImplKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.a.e.openLock[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.a.e.openLock[]) from 0x0036: INVOKE (r0v1 com.iloq.lock.communication.sdk.a.e.openLock[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/openLock;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getIloqLockCommunicationSdkInstance", "Ljava/lang/String;", "getNfcDeviceType", "()Ljava/lang/String;", "openLock", "e1", "IloqLockCommunicationSdkApi", "readNfcDeviceInfo"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class openLock {
    NFC_LOCK("com.iloq:nfclock"),
    NFC_READER("com.iloq:nfcreader"),
    K5_KEY(IloqMobileKeyUpdaterImplKt.NFC_DEVICE_TYPE_ILOQ_NFC_K20_KEY),
    K55S_2_KEY(IloqMobileKeyUpdaterImplKt.NFC_DEVICE_TYPE_ILOQ_NFC_SNOOPY_KEY);

    private static final /* synthetic */ EnumEntries getKeyId;

    /* JADX INFO: renamed from: openLock, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: getIloqLockCommunicationSdkInstance, reason: from kotlin metadata */
    private final String openLock;

    /* JADX INFO: renamed from: com.iloq.lock.communication.sdk.a.e.openLock$openLock, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/openLock$openLock;", "", "<init>", "()V", "", "p0", "Lcom/iloq/lock/communication/sdk/a/e/openLock;", "readNfcDeviceInfo", "(Ljava/lang/String;)Lcom/iloq/lock/communication/sdk/a/e/openLock;"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static openLock readNfcDeviceInfo(String p0) {
            openLock next;
            Intrinsics.checkNotNullParameter(p0, "");
            Iterator<openLock> it = openLock.readNfcDeviceInfo().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getOpenLock(), p0));
            openLock openlock = next;
            if (openlock != null) {
                return openlock;
            }
            throw new IllegalArgumentException("can not create NfcDeviceType, invalid device ID");
        }
    }

    static {
        getKeyId = EnumEntriesKt.enumEntries(new openLock[]{r0, r1, r2, r3});
    }

    private openLock(String str) {
        super(str, i);
        this.openLock = str;
    }

    public static EnumEntries<openLock> readNfcDeviceInfo() {
        return getKeyId;
    }

    public static openLock valueOf(String str) {
        return (openLock) Enum.valueOf(openLock.class, str);
    }

    public static openLock[] values() {
        return (openLock[]) KeyData.clone();
    }

    /* JADX INFO: renamed from: getNfcDeviceType, reason: from getter */
    public final String getOpenLock() {
        return this.openLock;
    }
}
