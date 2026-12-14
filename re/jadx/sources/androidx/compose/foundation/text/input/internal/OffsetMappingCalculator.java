package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: OffsetMappingCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "", "<init>", "()V", "ops", "Landroidx/compose/foundation/text/input/internal/OpArray;", "[I", "opsSize", "", "recordEditOperation", "", "sourceStart", "sourceEnd", "newLength", "mapFromSource", "Landroidx/compose/ui/text/TextRange;", TypedValues.CycleType.S_WAVE_OFFSET, "mapFromSource--jx7JFs", "(I)J", "mapFromDest", "mapFromDest--jx7JFs", "map", "fromSource", "", "map-fzxv0v0", "(IZ)J", "mapStep", "opOffset", "untransformedLen", "transformedLen", "mapStep-C6u-MEY", "(IIIIZ)J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffsetMappingCalculator {
    public static final int $stable = 8;
    private int[] ops = OpArray.m2233constructorimpl(10);
    private int opsSize;

    /* JADX INFO: renamed from: map-fzxv0v0, reason: not valid java name */
    private final long m2228mapfzxv0v0(int offset, boolean fromSource) {
        int i2;
        int iMin;
        int[] iArr = this.ops;
        int i3 = this.opsSize;
        if (i3 >= 0) {
            if (fromSource) {
                iMin = offset;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = i4 * 3;
                    int i6 = iArr[i5];
                    int i7 = iArr[i5 + 1];
                    int i8 = iArr[i5 + 2];
                    long jM2229mapStepC6uMEY = m2229mapStepC6uMEY(iMin, i6, i7, i8, fromSource);
                    long jM2229mapStepC6uMEY2 = m2229mapStepC6uMEY(offset, i6, i7, i8, fromSource);
                    iMin = Math.min(TextRange.m8909getStartimpl(jM2229mapStepC6uMEY), TextRange.m8909getStartimpl(jM2229mapStepC6uMEY2));
                    offset = Math.max(TextRange.m8904getEndimpl(jM2229mapStepC6uMEY), TextRange.m8904getEndimpl(jM2229mapStepC6uMEY2));
                }
            } else {
                int i9 = i3 - 1;
                iMin = offset;
                while (-1 < i9) {
                    int i10 = i9 * 3;
                    int i11 = iArr[i10];
                    int i12 = iArr[i10 + 1];
                    int i13 = iArr[i10 + 2];
                    OffsetMappingCalculator offsetMappingCalculator = this;
                    boolean z2 = fromSource;
                    long jM2229mapStepC6uMEY3 = offsetMappingCalculator.m2229mapStepC6uMEY(iMin, i11, i12, i13, z2);
                    long jM2229mapStepC6uMEY4 = offsetMappingCalculator.m2229mapStepC6uMEY(offset, i11, i12, i13, z2);
                    iMin = Math.min(TextRange.m8909getStartimpl(jM2229mapStepC6uMEY3), TextRange.m8909getStartimpl(jM2229mapStepC6uMEY4));
                    offset = Math.max(TextRange.m8904getEndimpl(jM2229mapStepC6uMEY3), TextRange.m8904getEndimpl(jM2229mapStepC6uMEY4));
                    i9--;
                    this = offsetMappingCalculator;
                    fromSource = z2;
                }
            }
            i2 = offset;
            offset = iMin;
        } else {
            i2 = offset;
        }
        return TextRangeKt.TextRange(offset, i2);
    }

    /* JADX INFO: renamed from: mapStep-C6u-MEY, reason: not valid java name */
    private final long m2229mapStepC6uMEY(int offset, int opOffset, int untransformedLen, int transformedLen, boolean fromSource) {
        int i2 = fromSource ? untransformedLen : transformedLen;
        if (fromSource) {
            untransformedLen = transformedLen;
        }
        if (offset < opOffset) {
            return TextRangeKt.TextRange(offset);
        }
        if (offset == opOffset) {
            return i2 == 0 ? TextRangeKt.TextRange(opOffset, untransformedLen + opOffset) : TextRangeKt.TextRange(opOffset);
        }
        if (offset < opOffset + i2) {
            return untransformedLen == 0 ? TextRangeKt.TextRange(opOffset) : TextRangeKt.TextRange(opOffset, untransformedLen + opOffset);
        }
        return TextRangeKt.TextRange((offset - i2) + untransformedLen);
    }

    /* JADX INFO: renamed from: mapFromDest--jx7JFs, reason: not valid java name */
    public final long m2230mapFromDestjx7JFs(int offset) {
        return m2228mapfzxv0v0(offset, false);
    }

    /* JADX INFO: renamed from: mapFromSource--jx7JFs, reason: not valid java name */
    public final long m2231mapFromSourcejx7JFs(int offset) {
        return m2228mapfzxv0v0(offset, true);
    }

    public final void recordEditOperation(int sourceStart, int sourceEnd, int newLength) {
        if (!(newLength >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected newLen to be ≥ 0, was " + newLength);
        }
        int iMin = Math.min(sourceStart, sourceEnd);
        int iMax = Math.max(iMin, sourceEnd) - iMin;
        if (iMax >= 2 || iMax != newLength) {
            int i2 = this.opsSize + 1;
            if (i2 > OpArray.m2240getSizeimpl(this.ops)) {
                this.ops = OpArray.m2235copyOfpSmdads(this.ops, Math.max(i2 * 2, OpArray.m2240getSizeimpl(this.ops) * 2));
            }
            OpArray.m2242setimpl(this.ops, this.opsSize, iMin, iMax, newLength);
            this.opsSize = i2;
        }
    }
}
