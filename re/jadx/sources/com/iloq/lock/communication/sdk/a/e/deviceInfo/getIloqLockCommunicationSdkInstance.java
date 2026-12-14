package com.iloq.lock.communication.sdk.a.e.deviceInfo;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.a.e.c.getIloqLockCommunicationSdkInstance[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.a.e.c.getIloqLockCommunicationSdkInstance[]) from 0x001e: INVOKE (r0v1 com.iloq.lock.communication.sdk.a.e.c.getIloqLockCommunicationSdkInstance[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\u000b"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/c/getIloqLockCommunicationSdkInstance;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "readNfcDeviceInfo", "I", "IloqLockCommunicationSdkApi", "()I", "openLock", "getNfcDeviceType"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class getIloqLockCommunicationSdkInstance {
    FACTORY(130),
    PROGRAMMED(134);

    private static final /* synthetic */ EnumEntries getKeyPacket;

    /* JADX INFO: renamed from: openLock, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: readNfcDeviceInfo, reason: from kotlin metadata */
    private final int openLock;

    /* JADX INFO: renamed from: com.iloq.lock.communication.sdk.a.e.c.getIloqLockCommunicationSdkInstance$openLock, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/c/getIloqLockCommunicationSdkInstance$openLock;", "", "<init>", "()V", "", "p0", "Lcom/iloq/lock/communication/sdk/a/e/c/getIloqLockCommunicationSdkInstance;", "IloqLockCommunicationSdkApi", "(I)Lcom/iloq/lock/communication/sdk/a/e/c/getIloqLockCommunicationSdkInstance;"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static getIloqLockCommunicationSdkInstance IloqLockCommunicationSdkApi(int p0) {
            getIloqLockCommunicationSdkInstance next;
            Iterator<getIloqLockCommunicationSdkInstance> it = getIloqLockCommunicationSdkInstance.e1().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getOpenLock() != p0);
            getIloqLockCommunicationSdkInstance getiloqlockcommunicationsdkinstance = next;
            return getiloqlockcommunicationsdkinstance == null ? getIloqLockCommunicationSdkInstance.FACTORY : getiloqlockcommunicationsdkinstance;
        }
    }

    static {
        getKeyPacket = EnumEntriesKt.enumEntries(new getIloqLockCommunicationSdkInstance[]{r0, r1});
    }

    private getIloqLockCommunicationSdkInstance(int i2) {
        super(str, i);
        this.openLock = i2;
    }

    public static EnumEntries<getIloqLockCommunicationSdkInstance> e1() {
        return getKeyPacket;
    }

    public static getIloqLockCommunicationSdkInstance valueOf(String str) {
        return (getIloqLockCommunicationSdkInstance) Enum.valueOf(getIloqLockCommunicationSdkInstance.class, str);
    }

    public static getIloqLockCommunicationSdkInstance[] values() {
        return (getIloqLockCommunicationSdkInstance[]) e1.clone();
    }

    /* JADX INFO: renamed from: IloqLockCommunicationSdkApi, reason: from getter */
    public final int getOpenLock() {
        return this.openLock;
    }
}
