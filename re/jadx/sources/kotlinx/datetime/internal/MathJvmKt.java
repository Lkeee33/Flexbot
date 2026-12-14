package kotlinx.datetime.internal;

/* JADX INFO: compiled from: mathJvm.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class MathJvmKt {
    public static final int safeAdd(int i2, int i3) {
        return Math.addExact(i2, i3);
    }

    public static final long safeAdd(long j2, long j3) {
        return Math.addExact(j2, j3);
    }

    public static final int safeMultiply(int i2, int i3) {
        return Math.multiplyExact(i2, i3);
    }

    public static final long safeMultiply(long j2, long j3) {
        return Math.multiplyExact(j2, j3);
    }
}
