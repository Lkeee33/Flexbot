package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntOffset.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0087\b¢\u0006\u0002\u0010\u0005\u001a'\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\r\u001a\u00020\u000e*\u00020\u0001H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0011\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0015\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001c\u0010\u0011\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0004\b\u0017\u0010\u0014\u001a\u001c\u0010\u0015\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0004\b\u0018\u0010\u0014\u001a\u0013\u0010\u0019\u001a\u00020\u0001*\u00020\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"IntOffset", "Landroidx/compose/ui/unit/IntOffset;", "x", "", "y", "(II)J", "lerp", "start", "stop", "fraction", "", "lerp-81ZRxRo", "(JJF)J", "toOffset", "Landroidx/compose/ui/geometry/Offset;", "toOffset--gyyYBs", "(J)J", "plus", TypedValues.CycleType.S_WAVE_OFFSET, "plus-Nv-tHpc", "(JJ)J", "minus", "minus-Nv-tHpc", "plus-oCl6YwE", "minus-oCl6YwE", "round", "round-k-4lQ0M", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IntOffsetKt {
    @Stable
    public static final long IntOffset(int i2, int i3) {
        return IntOffset.m9627constructorimpl((((long) i3) & 4294967295L) | (((long) i2) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: lerp-81ZRxRo, reason: not valid java name */
    public static final long m9645lerp81ZRxRo(long j2, long j3, float f2) {
        return IntOffset.m9627constructorimpl((((long) MathHelpersKt.lerp(IntOffset.m9633getXimpl(j2), IntOffset.m9633getXimpl(j3), f2)) << 32) | (((long) MathHelpersKt.lerp(IntOffset.m9634getYimpl(j2), IntOffset.m9634getYimpl(j3), f2)) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: minus-Nv-tHpc, reason: not valid java name */
    public static final long m9646minusNvtHpc(long j2, long j3) {
        return Offset.m6351constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) - IntOffset.m9633getXimpl(j3))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) - IntOffset.m9634getYimpl(j3))) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: minus-oCl6YwE, reason: not valid java name */
    public static final long m9647minusoCl6YwE(long j2, long j3) {
        return Offset.m6351constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m9633getXimpl(j2) - Float.intBitsToFloat((int) (j3 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(IntOffset.m9634getYimpl(j2) - Float.intBitsToFloat((int) (j3 & 4294967295L)))) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: plus-Nv-tHpc, reason: not valid java name */
    public static final long m9648plusNvtHpc(long j2, long j3) {
        return Offset.m6351constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) + IntOffset.m9633getXimpl(j3))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) + IntOffset.m9634getYimpl(j3))) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: plus-oCl6YwE, reason: not valid java name */
    public static final long m9649plusoCl6YwE(long j2, long j3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) + IntOffset.m9633getXimpl(j2);
        return Offset.m6351constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 & 4294967295L)) + IntOffset.m9634getYimpl(j2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: round-k-4lQ0M, reason: not valid java name */
    public static final long m9650roundk4lQ0M(long j2) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j2 >> 32)));
        return IntOffset.m9627constructorimpl((((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: toOffset--gyyYBs, reason: not valid java name */
    public static final long m9651toOffsetgyyYBs(long j2) {
        float fM9633getXimpl = IntOffset.m9633getXimpl(j2);
        return Offset.m6351constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m9634getYimpl(j2))) & 4294967295L) | (Float.floatToRawIntBits(fM9633getXimpl) << 32));
    }
}
