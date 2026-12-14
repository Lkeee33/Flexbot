package kotlin.time;

import androidx.compose.animation.core.Motion$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface TimeSource {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/time/TimeSource$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lkotlin/time/TimeSource$Monotonic;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "ValueTimeMark", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Monotonic implements WithComparableMarks {
        public static final Monotonic INSTANCE = new Monotonic();

        /* JADX INFO: compiled from: TimeSource.kt */
        @JvmInline
        public static final class ValueTimeMark implements ComparableTimeMark {
            public final long reading;

            public /* synthetic */ ValueTimeMark(long j2) {
                this.reading = j2;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ ValueTimeMark m22857boximpl(long j2) {
                return new ValueTimeMark(j2);
            }

            /* JADX INFO: renamed from: compareTo-6eNON_k, reason: not valid java name */
            public static final int m22858compareTo6eNON_k(long j2, long j3) {
                long jM22867minus6eNON_k = m22867minus6eNON_k(j2, j3);
                Duration.Companion.getClass();
                return Duration.m22776compareToLRDsOJo(jM22867minus6eNON_k, Duration.ZERO);
            }

            /* JADX INFO: renamed from: compareTo-impl, reason: not valid java name */
            public static int m22859compareToimpl(long j2, ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                ValueTimeMark valueTimeMarkM22857boximpl = m22857boximpl(j2);
                valueTimeMarkM22857boximpl.getClass();
                return ComparableTimeMark.DefaultImpls.compareTo(valueTimeMarkM22857boximpl, other);
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static long m22860constructorimpl(long j2) {
                return j2;
            }

            /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
            public static long m22861elapsedNowUwyO8pc(long j2) {
                MonotonicTimeSource.INSTANCE.getClass();
                return LongSaturatedMathKt.saturatingDiff(MonotonicTimeSource.read(), j2, DurationUnit.NANOSECONDS);
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m22862equalsimpl(long j2, Object obj) {
                return (obj instanceof ValueTimeMark) && j2 == ((ValueTimeMark) obj).reading;
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m22863equalsimpl0(long j2, long j3) {
                return j2 == j3;
            }

            /* JADX INFO: renamed from: hasNotPassedNow-impl, reason: not valid java name */
            public static boolean m22864hasNotPassedNowimpl(long j2) {
                return Duration.m22803isNegativeimpl(m22861elapsedNowUwyO8pc(j2));
            }

            /* JADX INFO: renamed from: hasPassedNow-impl, reason: not valid java name */
            public static boolean m22865hasPassedNowimpl(long j2) {
                return !Duration.m22803isNegativeimpl(m22861elapsedNowUwyO8pc(j2));
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m22866hashCodeimpl(long j2) {
                return Long.hashCode(j2);
            }

            /* JADX INFO: renamed from: minus-6eNON_k, reason: not valid java name */
            public static final long m22867minus6eNON_k(long j2, long j3) {
                MonotonicTimeSource.INSTANCE.getClass();
                return LongSaturatedMathKt.saturatingOriginsDiff(j2, j3, DurationUnit.NANOSECONDS);
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public static long m22868minusLRDsOJo(long j2, long j3) {
                MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.INSTANCE;
                long jM22821unaryMinusUwyO8pc = Duration.m22821unaryMinusUwyO8pc(j3);
                monotonicTimeSource.getClass();
                return m22860constructorimpl(LongSaturatedMathKt.m22852saturatingAddNuflL3o(j2, DurationUnit.NANOSECONDS, jM22821unaryMinusUwyO8pc));
            }

            /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
            public static long m22869minusUwyO8pc(long j2, ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (other instanceof ValueTimeMark) {
                    return m22867minus6eNON_k(j2, ((ValueTimeMark) other).reading);
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) m22871toStringimpl(j2)) + " and " + other);
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public static long m22870plusLRDsOJo(long j2, long j3) {
                MonotonicTimeSource.INSTANCE.getClass();
                return m22860constructorimpl(LongSaturatedMathKt.m22852saturatingAddNuflL3o(j2, DurationUnit.NANOSECONDS, j3));
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m22871toStringimpl(long j2) {
                return Motion$$ExternalSyntheticOutline0.m("ValueTimeMark(reading=", j2, ')');
            }

            @Override // java.lang.Comparable
            public final /* bridge */ int compareTo(ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
            }

            @Override // kotlin.time.TimeMark
            /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
            public final long mo22767elapsedNowUwyO8pc() {
                return m22861elapsedNowUwyO8pc(this.reading);
            }

            public final boolean equals(Object obj) {
                return m22862equalsimpl(this.reading, obj);
            }

            @Override // kotlin.time.TimeMark
            public final boolean hasPassedNow() {
                return m22865hasPassedNowimpl(this.reading);
            }

            public final int hashCode() {
                return m22866hashCodeimpl(this.reading);
            }

            @Override // kotlin.time.ComparableTimeMark
            /* JADX INFO: renamed from: minus-UwyO8pc */
            public final long mo22769minusUwyO8pc(ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m22869minusUwyO8pc(this.reading, other);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public final ComparableTimeMark mo22768plusLRDsOJo(long j2) {
                return m22857boximpl(m22870plusLRDsOJo(this.reading, j2));
            }

            @Override // kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public final TimeMark mo22768plusLRDsOJo(long j2) {
                return m22857boximpl(m22870plusLRDsOJo(this.reading, j2));
            }

            public final String toString() {
                return m22871toStringimpl(this.reading);
            }
        }

        private Monotonic() {
        }

        @Override // kotlin.time.TimeSource
        public final TimeMark markNow() {
            return ValueTimeMark.m22857boximpl(MonotonicTimeSource.INSTANCE.m22854markNowz9LOYto());
        }

        public final String toString() {
            MonotonicTimeSource.INSTANCE.getClass();
            return "TimeSource(System.nanoTime())";
        }
    }

    /* JADX INFO: compiled from: TimeSource.kt */
    public interface WithComparableMarks extends TimeSource {
    }

    TimeMark markNow();
}
