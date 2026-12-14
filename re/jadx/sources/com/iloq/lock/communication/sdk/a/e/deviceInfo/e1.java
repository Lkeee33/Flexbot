package com.iloq.lock.communication.sdk.a.e.deviceInfo;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.a.e.c.e1[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.a.e.c.e1[]) from 0x001a: INVOKE (r0v1 com.iloq.lock.communication.sdk.a.e.c.e1[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0080\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\nj\u0002\b\f"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/c/e1;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "getNfcDeviceType", "()I", "IloqLockCommunicationSdkApi", "I", "e1", "readNfcDeviceInfo", "openLock"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e1 {
    Type0(0),
    Type1(1);


    /* JADX INFO: renamed from: getNfcDeviceType, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: IloqLockCommunicationSdkApi, reason: from kotlin metadata */
    private final int readNfcDeviceInfo;

    /* JADX INFO: renamed from: com.iloq.lock.communication.sdk.a.e.c.e1$getNfcDeviceType, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/c/e1$getNfcDeviceType;", "", "<init>", "()V", "", "p0", "Lcom/iloq/lock/communication/sdk/a/e/c/e1;", "e1", "(J)Lcom/iloq/lock/communication/sdk/a/e/c/e1;"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static e1 e1(long p0) {
            return p0 >= 2000 ? e1.Type1 : e1.Type0;
        }
    }

    static {
        EnumEntriesKt.enumEntries(e1VarArr);
        INSTANCE = new Companion(null);
    }

    private e1(int i2) {
        super(str, i);
        this.readNfcDeviceInfo = i2;
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) readNfcDeviceInfo.clone();
    }

    /* JADX INFO: renamed from: e1, reason: from getter */
    public final int getReadNfcDeviceInfo() {
        return this.readNfcDeviceInfo;
    }

    public final int getNfcDeviceType() {
        return this.readNfcDeviceInfo;
    }
}
