package kotlin.time;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ComparableTimeMark extends TimeMark, Comparable<ComparableTimeMark> {

    /* JADX INFO: compiled from: TimeSource.kt */
    public static final class DefaultImpls {
        public static int compareTo(ComparableTimeMark comparableTimeMark, ComparableTimeMark other) {
            Intrinsics.checkNotNullParameter(other, "other");
            long jMo22769minusUwyO8pc = comparableTimeMark.mo22769minusUwyO8pc(other);
            Duration.Companion.getClass();
            return Duration.m22776compareToLRDsOJo(jMo22769minusUwyO8pc, Duration.ZERO);
        }

        public static boolean hasNotPassedNow(ComparableTimeMark comparableTimeMark) {
            return TimeMark.DefaultImpls.hasNotPassedNow(comparableTimeMark);
        }

        public static boolean hasPassedNow(ComparableTimeMark comparableTimeMark) {
            return TimeMark.DefaultImpls.hasPassedNow(comparableTimeMark);
        }

        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public static ComparableTimeMark m22770minusLRDsOJo(ComparableTimeMark comparableTimeMark, long j2) {
            return comparableTimeMark.mo22768plusLRDsOJo(Duration.m22821unaryMinusUwyO8pc(j2));
        }
    }

    /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
    long mo22769minusUwyO8pc(ComparableTimeMark comparableTimeMark);

    @Override // kotlin.time.TimeMark
    /* JADX INFO: renamed from: plus-LRDsOJo */
    ComparableTimeMark mo22768plusLRDsOJo(long j2);
}
