package com.iloq.lock.communication.sdk.api.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.lock.communication.sdk.api.data.LocationInfo[], still in use, count: 1, list:
  (r0v1 com.iloq.lock.communication.sdk.api.data.LocationInfo[]) from 0x0052: INVOKE (r0v1 com.iloq.lock.communication.sdk.api.data.LocationInfo[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/LocationInfo;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "value", "I", "getValue", "()I", "LOCATION_NOT_REQUIRED", "LOCATION_AVAILABLE", "LOCATION_NOT_PRECISE", "LOCATION_POSSIBLY_FAKED", "LOCATION_PERMISSION_MISSING", "LOCATION_TIMEOUT", "LOCATION_DISABLED"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationInfo {
    LOCATION_NOT_REQUIRED(0),
    LOCATION_AVAILABLE(1),
    LOCATION_NOT_PRECISE(3),
    LOCATION_POSSIBLY_FAKED(4),
    LOCATION_PERMISSION_MISSING(8),
    LOCATION_TIMEOUT(16),
    LOCATION_DISABLED(32);

    private static final /* synthetic */ EnumEntries IloqLockCommunicationSdkApi;
    private final int value;

    static {
        IloqLockCommunicationSdkApi = EnumEntriesKt.enumEntries(locationInfoArr);
    }

    private LocationInfo(int i2) {
        super(str, i);
        this.value = i2;
    }

    public static EnumEntries<LocationInfo> getEntries() {
        return IloqLockCommunicationSdkApi;
    }

    public static LocationInfo valueOf(String str) {
        return (LocationInfo) Enum.valueOf(LocationInfo.class, str);
    }

    public static LocationInfo[] values() {
        return (LocationInfo[]) openLock.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
