package kotlin.time;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class AdjustedTimeMark implements TimeMark {
    public final long adjustment;
    public final TimeMark mark;

    public AdjustedTimeMark(TimeMark mark, long j2) {
        Intrinsics.checkNotNullParameter(mark, "mark");
        this.mark = mark;
        this.adjustment = j2;
    }

    @Override // kotlin.time.TimeMark
    /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
    public final long mo22767elapsedNowUwyO8pc() {
        return Duration.m22805minusLRDsOJo(this.mark.mo22767elapsedNowUwyO8pc(), this.adjustment);
    }

    @Override // kotlin.time.TimeMark
    public final /* bridge */ boolean hasPassedNow() {
        return TimeMark.DefaultImpls.hasPassedNow(this);
    }

    @Override // kotlin.time.TimeMark
    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public final TimeMark mo22768plusLRDsOJo(long j2) {
        return new AdjustedTimeMark(this.mark, Duration.m22806plusLRDsOJo(this.adjustment, j2));
    }
}
