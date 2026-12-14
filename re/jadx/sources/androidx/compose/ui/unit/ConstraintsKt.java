package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.facebook.react.uimanager.ViewProps;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Constraints.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0013\u001a\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001H\u0000\u001a-\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010 \u001a\u0010\u0010!\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0001H\u0000\u001a\u0011\u0010\"\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0001H\u0082\b\u001a5\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u00012\b\b\u0002\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010 \u001a\u0019\u0010$\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010$\u001a\u00020(*\u00020\u001b2\u0006\u0010\u0019\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010'\u001a\u001b\u0010*\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010+\u001a\u00020\u0001H\u0007¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010.\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010/\u001a\u00020\u0001H\u0007¢\u0006\u0004\b0\u0010-\u001a\u001b\u00101\u001a\u000202*\u00020\u001b2\u0006\u0010\u0019\u001a\u00020(H\u0007¢\u0006\u0004\b3\u00104\u001a'\u00105\u001a\u00020\u001b*\u00020\u001b2\b\b\u0002\u00106\u001a\u00020\u00012\b\b\u0002\u00107\u001a\u00020\u0001H\u0007¢\u0006\u0004\b8\u00109\u001a\u0019\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u00012\u0006\u0010<\u001a\u00020\u0001H\u0082\b\u001a\u0011\u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020\u0001H\u0082\b\u001a\u0011\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u0001H\u0082\b\u001a\u0011\u0010A\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u0001H\u0082\b\u001a\u0011\u0010C\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u0001H\u0082\b\u001a\u0011\u0010D\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u0001H\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0010\u001a\u00020\u00038\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0012¨\u0006E"}, d2 = {"Infinity", "", "FocusMask", "", "MinFocusBits", "MaxAllowedForMinFocusBits", "MinFocusMask", "MinNonFocusBits", "MaxAllowedForMinNonFocusBits", "MinNonFocusMask", "MaxFocusBits", "MaxAllowedForMaxFocusBits", "MaxFocusMask", "MaxNonFocusBits", "MaxAllowedForMaxNonFocusBits", "MaxNonFocusMask", "MaxDimensionsAndFocusMask", "getMaxDimensionsAndFocusMask$annotations", "()V", "throwInvalidConstraintException", "", "widthVal", "heightVal", "throwInvalidConstraintsSizeException", "", MetricsConfigurationConstants.SIZE_KEY, "createConstraints", "Landroidx/compose/ui/unit/Constraints;", ViewProps.MIN_WIDTH, ViewProps.MAX_WIDTH, ViewProps.MIN_HEIGHT, ViewProps.MAX_HEIGHT, "(IIII)J", "bitsNeedForSizeUnchecked", "maxAllowedForSize", androidx.constraintlayout.widget.Constraints.TAG, "constrain", "otherConstraints", "constrain-N9IONVI", "(JJ)J", "Landroidx/compose/ui/unit/IntSize;", "constrain-4WqzIAM", "constrainWidth", "width", "constrainWidth-K40F9xA", "(JI)I", "constrainHeight", "height", "constrainHeight-K40F9xA", "isSatisfiedBy", "", "isSatisfiedBy-4WqzIAM", "(JJ)Z", TypedValues.CycleType.S_WAVE_OFFSET, "horizontal", "vertical", "offset-NN6Ew-U", "(JII)J", "addMaxWithMinimum", "max", "value", "indexToBitOffset", "index", "bitOffsetToIndex", "bits", "minHeightOffsets", "bitOffset", "widthMask", "heightMask", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConstraintsKt {
    private static final long FocusMask = 3;
    private static final int Infinity = Integer.MAX_VALUE;
    private static final int MaxAllowedForMaxFocusBits = 8190;
    private static final int MaxAllowedForMaxNonFocusBits = 262142;
    private static final int MaxAllowedForMinFocusBits = 32766;
    private static final int MaxAllowedForMinNonFocusBits = 65534;
    public static final long MaxDimensionsAndFocusMask = -8589934589L;
    private static final int MaxFocusBits = 18;
    private static final int MaxFocusMask = 262143;
    private static final int MaxNonFocusBits = 13;
    private static final int MaxNonFocusMask = 8191;
    private static final int MinFocusBits = 16;
    private static final int MinFocusMask = 65535;
    private static final int MinNonFocusBits = 15;
    private static final int MinNonFocusMask = 32767;

    @Stable
    public static final long Constraints(int i2, int i3, int i4, int i5) {
        if (!((i4 >= 0) & (i3 >= i2) & (i5 >= i4) & (i2 >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return createConstraints(i2, i3, i4, i5);
    }

    public static /* synthetic */ long Constraints$default(int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = 0;
        }
        if ((i6 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return Constraints(i2, i3, i4, i5);
    }

    private static final int addMaxWithMinimum(int i2, int i3) {
        if (i2 == Integer.MAX_VALUE) {
            return i2;
        }
        int i4 = i2 + i3;
        if (i4 < 0) {
            return 0;
        }
        return i4;
    }

    private static final int bitOffsetToIndex(int i2) {
        return (i2 >> 1) + (i2 & 1);
    }

    public static final int bitsNeedForSizeUnchecked(int i2) {
        if (i2 < MaxNonFocusMask) {
            return 13;
        }
        if (i2 < 32767) {
            return 15;
        }
        if (i2 < 65535) {
            return 16;
        }
        return i2 < MaxFocusMask ? 18 : 255;
    }

    @Stable
    /* JADX INFO: renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m9472constrain4WqzIAM(long j2, long j3) {
        int i2 = (int) (j3 >> 32);
        int iM9460getMinWidthimpl = Constraints.m9460getMinWidthimpl(j2);
        int iM9458getMaxWidthimpl = Constraints.m9458getMaxWidthimpl(j2);
        if (i2 < iM9460getMinWidthimpl) {
            i2 = iM9460getMinWidthimpl;
        }
        if (i2 <= iM9458getMaxWidthimpl) {
            iM9458getMaxWidthimpl = i2;
        }
        int i3 = (int) (j3 & 4294967295L);
        int iM9459getMinHeightimpl = Constraints.m9459getMinHeightimpl(j2);
        int iM9457getMaxHeightimpl = Constraints.m9457getMaxHeightimpl(j2);
        if (i3 < iM9459getMinHeightimpl) {
            i3 = iM9459getMinHeightimpl;
        }
        if (i3 <= iM9457getMaxHeightimpl) {
            iM9457getMaxHeightimpl = i3;
        }
        return IntSize.m9671constructorimpl((((long) iM9458getMaxWidthimpl) << 32) | (((long) iM9457getMaxHeightimpl) & 4294967295L));
    }

    /* JADX INFO: renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m9473constrainN9IONVI(long j2, long j3) {
        int iM9460getMinWidthimpl = Constraints.m9460getMinWidthimpl(j2);
        int iM9458getMaxWidthimpl = Constraints.m9458getMaxWidthimpl(j2);
        int iM9459getMinHeightimpl = Constraints.m9459getMinHeightimpl(j2);
        int iM9457getMaxHeightimpl = Constraints.m9457getMaxHeightimpl(j2);
        int iM9460getMinWidthimpl2 = Constraints.m9460getMinWidthimpl(j3);
        if (iM9460getMinWidthimpl2 < iM9460getMinWidthimpl) {
            iM9460getMinWidthimpl2 = iM9460getMinWidthimpl;
        }
        if (iM9460getMinWidthimpl2 > iM9458getMaxWidthimpl) {
            iM9460getMinWidthimpl2 = iM9458getMaxWidthimpl;
        }
        int iM9458getMaxWidthimpl2 = Constraints.m9458getMaxWidthimpl(j3);
        if (iM9458getMaxWidthimpl2 >= iM9460getMinWidthimpl) {
            iM9460getMinWidthimpl = iM9458getMaxWidthimpl2;
        }
        if (iM9460getMinWidthimpl <= iM9458getMaxWidthimpl) {
            iM9458getMaxWidthimpl = iM9460getMinWidthimpl;
        }
        int iM9459getMinHeightimpl2 = Constraints.m9459getMinHeightimpl(j3);
        if (iM9459getMinHeightimpl2 < iM9459getMinHeightimpl) {
            iM9459getMinHeightimpl2 = iM9459getMinHeightimpl;
        }
        if (iM9459getMinHeightimpl2 > iM9457getMaxHeightimpl) {
            iM9459getMinHeightimpl2 = iM9457getMaxHeightimpl;
        }
        int iM9457getMaxHeightimpl2 = Constraints.m9457getMaxHeightimpl(j3);
        if (iM9457getMaxHeightimpl2 >= iM9459getMinHeightimpl) {
            iM9459getMinHeightimpl = iM9457getMaxHeightimpl2;
        }
        if (iM9459getMinHeightimpl <= iM9457getMaxHeightimpl) {
            iM9457getMaxHeightimpl = iM9459getMinHeightimpl;
        }
        return Constraints(iM9460getMinWidthimpl2, iM9458getMaxWidthimpl, iM9459getMinHeightimpl2, iM9457getMaxHeightimpl);
    }

    @Stable
    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m9474constrainHeightK40F9xA(long j2, int i2) {
        int iM9459getMinHeightimpl = Constraints.m9459getMinHeightimpl(j2);
        int iM9457getMaxHeightimpl = Constraints.m9457getMaxHeightimpl(j2);
        if (i2 < iM9459getMinHeightimpl) {
            i2 = iM9459getMinHeightimpl;
        }
        return i2 > iM9457getMaxHeightimpl ? iM9457getMaxHeightimpl : i2;
    }

    @Stable
    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m9475constrainWidthK40F9xA(long j2, int i2) {
        int iM9460getMinWidthimpl = Constraints.m9460getMinWidthimpl(j2);
        int iM9458getMaxWidthimpl = Constraints.m9458getMaxWidthimpl(j2);
        if (i2 < iM9460getMinWidthimpl) {
            i2 = iM9460getMinWidthimpl;
        }
        return i2 > iM9458getMaxWidthimpl ? iM9458getMaxWidthimpl : i2;
    }

    public static final long createConstraints(int i2, int i3, int i4, int i5) {
        int i6 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iBitsNeedForSizeUnchecked = bitsNeedForSizeUnchecked(i6);
        int i7 = i3 == Integer.MAX_VALUE ? i2 : i3;
        int iBitsNeedForSizeUnchecked2 = bitsNeedForSizeUnchecked(i7);
        if (iBitsNeedForSizeUnchecked + iBitsNeedForSizeUnchecked2 > 31) {
            throwInvalidConstraintException(i7, i6);
        }
        int i8 = i3 + 1;
        int i9 = i5 + 1;
        int i10 = iBitsNeedForSizeUnchecked2 - 13;
        return Constraints.m9446constructorimpl((((long) (i8 & (~(i8 >> 31)))) << 33) | ((long) ((i10 >> 1) + (i10 & 1))) | (((long) i2) << 2) | (((long) i4) << (iBitsNeedForSizeUnchecked2 + 2)) | (((long) (i9 & (~(i9 >> 31)))) << (iBitsNeedForSizeUnchecked2 + 33)));
    }

    public static /* synthetic */ void getMaxDimensionsAndFocusMask$annotations() {
    }

    private static final int heightMask(int i2) {
        return (1 << (18 - i2)) - 1;
    }

    private static final int indexToBitOffset(int i2) {
        return (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
    }

    @Stable
    /* JADX INFO: renamed from: isSatisfiedBy-4WqzIAM, reason: not valid java name */
    public static final boolean m9476isSatisfiedBy4WqzIAM(long j2, long j3) {
        int iM9460getMinWidthimpl = Constraints.m9460getMinWidthimpl(j2);
        int iM9458getMaxWidthimpl = Constraints.m9458getMaxWidthimpl(j2);
        int i2 = (int) (j3 >> 32);
        if (iM9460getMinWidthimpl > i2 || i2 > iM9458getMaxWidthimpl) {
            return false;
        }
        int i3 = (int) (j3 & 4294967295L);
        return Constraints.m9459getMinHeightimpl(j2) <= i3 && i3 <= Constraints.m9457getMaxHeightimpl(j2);
    }

    private static final int maxAllowedForSize(int i2) {
        if (i2 < MaxNonFocusMask) {
            return MaxAllowedForMaxNonFocusBits;
        }
        if (i2 < 32767) {
            return MaxAllowedForMinNonFocusBits;
        }
        if (i2 < 65535) {
            return MaxAllowedForMinFocusBits;
        }
        if (i2 < MaxFocusMask) {
            return MaxAllowedForMaxFocusBits;
        }
        throwInvalidConstraintsSizeException(i2);
        throw new KotlinNothingValueException();
    }

    private static final int minHeightOffsets(int i2) {
        return i2 + 15;
    }

    @Stable
    /* JADX INFO: renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m9477offsetNN6EwU(long j2, int i2, int i3) {
        int iM9460getMinWidthimpl = Constraints.m9460getMinWidthimpl(j2) + i2;
        if (iM9460getMinWidthimpl < 0) {
            iM9460getMinWidthimpl = 0;
        }
        int iM9458getMaxWidthimpl = Constraints.m9458getMaxWidthimpl(j2);
        if (iM9458getMaxWidthimpl != Integer.MAX_VALUE && (iM9458getMaxWidthimpl = iM9458getMaxWidthimpl + i2) < 0) {
            iM9458getMaxWidthimpl = 0;
        }
        int iM9459getMinHeightimpl = Constraints.m9459getMinHeightimpl(j2) + i3;
        if (iM9459getMinHeightimpl < 0) {
            iM9459getMinHeightimpl = 0;
        }
        int iM9457getMaxHeightimpl = Constraints.m9457getMaxHeightimpl(j2);
        return Constraints(iM9460getMinWidthimpl, iM9458getMaxWidthimpl, iM9459getMinHeightimpl, (iM9457getMaxHeightimpl == Integer.MAX_VALUE || (iM9457getMaxHeightimpl = iM9457getMaxHeightimpl + i3) >= 0) ? iM9457getMaxHeightimpl : 0);
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ long m9478offsetNN6EwU$default(long j2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return m9477offsetNN6EwU(j2, i2, i3);
    }

    public static final void throwInvalidConstraintException(int i2, int i3) {
        throw new IllegalArgumentException(ExternalValue$$ExternalSyntheticOutline0.m("Can't represent a width of ", i2, " and height of ", i3, " in Constraints"));
    }

    public static final Void throwInvalidConstraintsSizeException(int i2) {
        throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Can't represent a size of ", " in Constraints"));
    }

    private static final int widthMask(int i2) {
        return (1 << (i2 + 13)) - 1;
    }
}
