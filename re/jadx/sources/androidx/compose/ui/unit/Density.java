package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: classes13.dex */
@Immutable
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0013\u0010\b\u001a\u00020\u0003*\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r*\u00020\tH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\b\u001a\u00020\u0003*\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\f\u001a\u00020\r*\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\t*\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0010*\u00020\rH\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0003H\u0017¢\u0006\u0004\b\u0016\u0010\u000bJ\u0013\u0010\u0018\u001a\u00020\u0010*\u00020\u0003H\u0017¢\u0006\u0004\b\u0019\u0010\u001bJ\f\u0010\u001c\u001a\u00020\u001d*\u00020\u001eH\u0017J\u0013\u0010\u001f\u001a\u00020 *\u00020!H\u0017¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020!*\u00020 H\u0017¢\u0006\u0004\b%\u0010#R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/FontScaling;", "density", "", "getDensity$annotations", "()V", "getDensity", "()F", "toPx", "Landroidx/compose/ui/unit/Dp;", "toPx-0680j_4", "(F)F", "roundToPx", "", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "toPx--R2X_6o", "(J)F", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-u2uoSUM", "(I)F", "toSp", "toSp-kPz2Gy4", "(I)J", "(F)J", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "toSize-XkaWNTQ", "(J)J", "toDpSize", "toDpSize-k-rfVVM", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Density extends FontScaling {

    /* JADX INFO: compiled from: Density.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Stable
        public static /* synthetic */ void getDensity$annotations() {
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m9491roundToPxR2X_6o(Density density, long j2) {
            return Density.super.mo656roundToPxR2X_6o(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m9492roundToPx0680j_4(Density density, float f2) {
            return Density.super.mo657roundToPx0680j_4(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m9493toDpGaN1DYA(Density density, long j2) {
            return Density.super.mo658toDpGaN1DYA(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m9494toDpu2uoSUM(Density density, float f2) {
            return Density.super.mo659toDpu2uoSUM(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m9495toDpu2uoSUM(Density density, int i2) {
            return Density.super.mo660toDpu2uoSUM(i2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m9496toDpSizekrfVVM(Density density, long j2) {
            return Density.super.mo661toDpSizekrfVVM(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m9497toPxR2X_6o(Density density, long j2) {
            return Density.super.mo662toPxR2X_6o(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m9498toPx0680j_4(Density density, float f2) {
            return Density.super.mo663toPx0680j_4(f2);
        }

        @Stable
        @Deprecated
        public static Rect toRect(Density density, DpRect dpRect) {
            return Density.super.toRect(dpRect);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m9499toSizeXkaWNTQ(Density density, long j2) {
            return Density.super.mo664toSizeXkaWNTQ(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m9500toSp0xMU5do(Density density, float f2) {
            return Density.super.mo665toSp0xMU5do(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m9501toSpkPz2Gy4(Density density, float f2) {
            return Density.super.mo666toSpkPz2Gy4(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m9502toSpkPz2Gy4(Density density, int i2) {
            return Density.super.mo667toSpkPz2Gy4(i2);
        }
    }

    float getDensity();

    @Stable
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    default int mo656roundToPxR2X_6o(long j2) {
        return Math.round(mo662toPxR2X_6o(j2));
    }

    @Stable
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo657roundToPx0680j_4(float f2) {
        float fMo663toPx0680j_4 = mo663toPx0680j_4(f2);
        if (Float.isInfinite(fMo663toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo663toPx0680j_4);
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo659toDpu2uoSUM(float f2) {
        return Dp.m9505constructorimpl(f2 / getDensity());
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo660toDpu2uoSUM(int i2) {
        return Dp.m9505constructorimpl(i2 / getDensity());
    }

    @Stable
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo661toDpSizekrfVVM(long j2) {
        return j2 != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats ? DpKt.m9527DpSizeYgX7TsA(mo659toDpu2uoSUM(Float.intBitsToFloat((int) (j2 >> 32))), mo659toDpu2uoSUM(Float.intBitsToFloat((int) (j2 & 4294967295L)))) : DpSize.INSTANCE.m9612getUnspecifiedMYxV2XQ();
    }

    @Stable
    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo662toPxR2X_6o(long j2) {
        if (!TextUnitType.m9727equalsimpl0(TextUnit.m9698getTypeUIouoOA(j2), TextUnitType.INSTANCE.m9732getSpUIouoOA())) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        return mo663toPx0680j_4(mo658toDpGaN1DYA(j2));
    }

    @Stable
    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo663toPx0680j_4(float f2) {
        return getDensity() * f2;
    }

    @Stable
    default Rect toRect(DpRect dpRect) {
        return new Rect(mo663toPx0680j_4(dpRect.m9588getLeftD9Ej5fM()), mo663toPx0680j_4(dpRect.m9590getTopD9Ej5fM()), mo663toPx0680j_4(dpRect.m9589getRightD9Ej5fM()), mo663toPx0680j_4(dpRect.m9587getBottomD9Ej5fM()));
    }

    @Stable
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo664toSizeXkaWNTQ(long j2) {
        if (j2 == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            return Size.INSTANCE.m6436getUnspecifiedNHjbRc();
        }
        float fMo663toPx0680j_4 = mo663toPx0680j_4(DpSize.m9603getWidthD9Ej5fM(j2));
        float fMo663toPx0680j_5 = mo663toPx0680j_4(DpSize.m9601getHeightD9Ej5fM(j2));
        return Size.m6419constructorimpl((((long) Float.floatToRawIntBits(fMo663toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo663toPx0680j_5)) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo666toSpkPz2Gy4(float f2) {
        return mo665toSp0xMU5do(mo659toDpu2uoSUM(f2));
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo667toSpkPz2Gy4(int i2) {
        return mo665toSp0xMU5do(mo660toDpu2uoSUM(i2));
    }
}
