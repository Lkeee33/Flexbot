package n;

import com.iloq.lock.communication.sdk.api.data.LogType;

/* JADX INFO: loaded from: classes20.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8949a;

    static {
        int[] iArr = new int[LogType.values().length];
        try {
            iArr[LogType.SINGLE_AUDIT_TRAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LogType.FULL_AUDIT_TRAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LogType.LOCK_PROGRAMMING_PACKET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f8949a = iArr;
    }
}
