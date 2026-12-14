package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", TypedValues.AttributesType.S_TARGET, "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m9077updateRangeAfterDeletepWDy79M(long j2, long j3) {
        int iM8905getLengthimpl;
        int iM8907getMinimpl = TextRange.m8907getMinimpl(j2);
        int iM8906getMaximpl = TextRange.m8906getMaximpl(j2);
        if (TextRange.m8911intersects5zctL8(j3, j2)) {
            if (TextRange.m8899contains5zctL8(j3, j2)) {
                iM8907getMinimpl = TextRange.m8907getMinimpl(j3);
                iM8906getMaximpl = iM8907getMinimpl;
            } else {
                if (TextRange.m8899contains5zctL8(j2, j3)) {
                    iM8905getLengthimpl = TextRange.m8905getLengthimpl(j3);
                } else if (TextRange.m8900containsimpl(j3, iM8907getMinimpl)) {
                    iM8907getMinimpl = TextRange.m8907getMinimpl(j3);
                    iM8905getLengthimpl = TextRange.m8905getLengthimpl(j3);
                } else {
                    iM8906getMaximpl = TextRange.m8907getMinimpl(j3);
                }
                iM8906getMaximpl -= iM8905getLengthimpl;
            }
        } else if (iM8906getMaximpl > TextRange.m8907getMinimpl(j3)) {
            iM8907getMinimpl -= TextRange.m8905getLengthimpl(j3);
            iM8905getLengthimpl = TextRange.m8905getLengthimpl(j3);
            iM8906getMaximpl -= iM8905getLengthimpl;
        }
        return TextRangeKt.TextRange(iM8907getMinimpl, iM8906getMaximpl);
    }
}
