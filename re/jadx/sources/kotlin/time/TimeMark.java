package kotlin.time;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface TimeMark {

    /* JADX INFO: compiled from: TimeSource.kt */
    public static final class DefaultImpls {
        public static boolean hasNotPassedNow(TimeMark timeMark) {
            return Duration.m22803isNegativeimpl(timeMark.mo22767elapsedNowUwyO8pc());
        }

        public static boolean hasPassedNow(TimeMark timeMark) {
            return !Duration.m22803isNegativeimpl(timeMark.mo22767elapsedNowUwyO8pc());
        }

        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public static TimeMark m22855minusLRDsOJo(TimeMark timeMark, long j2) {
            return timeMark.mo22768plusLRDsOJo(Duration.m22821unaryMinusUwyO8pc(j2));
        }

        /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
        public static TimeMark m22856plusLRDsOJo(TimeMark timeMark, long j2) {
            return new AdjustedTimeMark(timeMark, j2);
        }
    }

    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    long mo22767elapsedNowUwyO8pc();

    boolean hasPassedNow();

    /* JADX INFO: renamed from: plus-LRDsOJo */
    TimeMark mo22768plusLRDsOJo(long j2);
}
