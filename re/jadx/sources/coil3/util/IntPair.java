package coil3.util;

import androidx.compose.animation.core.Motion$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: collections.kt */
/* JADX INFO: loaded from: classes22.dex */
@JvmInline
public final class IntPair {
    public final long value;

    public /* synthetic */ IntPair(long j2) {
        this.value = j2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IntPair m10599boximpl(long j2) {
        return new IntPair(j2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m10600constructorimpl(int i2, int i3) {
        return m10601constructorimpl((((long) i3) & 4294967295L) | (((long) i2) << 32));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m10601constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m10602equalsimpl(long j2, Object obj) {
        return (obj instanceof IntPair) && j2 == ((IntPair) obj).value;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m10603equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX INFO: renamed from: getFirst-impl, reason: not valid java name */
    public static final int m10604getFirstimpl(long j2) {
        return (int) (j2 >> 32);
    }

    /* JADX INFO: renamed from: getSecond-impl, reason: not valid java name */
    public static final int m10605getSecondimpl(long j2) {
        return (int) (j2 & 4294967295L);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m10606hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m10607toStringimpl(long j2) {
        return Motion$$ExternalSyntheticOutline0.m("IntPair(value=", j2, ')');
    }

    public final boolean equals(Object obj) {
        return m10602equalsimpl(this.value, obj);
    }

    public final int hashCode() {
        return m10606hashCodeimpl(this.value);
    }

    public final String toString() {
        return m10607toStringimpl(this.value);
    }
}
