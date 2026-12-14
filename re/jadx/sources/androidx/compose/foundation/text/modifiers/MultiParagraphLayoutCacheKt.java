package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: MultiParagraphLayoutCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0082\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"times", "Landroidx/compose/ui/unit/TextUnit;", "other", "times-NB67dxo", "(JJ)J", "DefaultFontSize", "J", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MultiParagraphLayoutCacheKt {
    private static final long DefaultFontSize = TextUnitKt.getSp(14);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: times-NB67dxo, reason: not valid java name */
    public static final long m2409timesNB67dxo(long j2, long j3) {
        if (!TextUnit.m9701isEmimpl(j3)) {
            throw new IllegalArgumentException("The multiplier must be in em, but was " + ((Object) TextUnit.m9706toStringimpl(j3)) + '.');
        }
        if (TextUnit.m9701isEmimpl(j2)) {
            throw new IllegalStateException("Cannot convert Em to Px when style.fontSize is Em (" + ((Object) TextUnit.m9706toStringimpl(j3)) + "). Please declare the style.fontSize with Sp units instead.");
        }
        if (TextUnit.m9697getRawTypeimpl(j2) != 0) {
            float fM9699getValueimpl = TextUnit.m9699getValueimpl(j3);
            TextUnitKt.m9712checkArithmeticR2X_6o(j2);
            return TextUnitKt.pack(TextUnit.m9697getRawTypeimpl(j2), TextUnit.m9699getValueimpl(j2) * fM9699getValueimpl);
        }
        long j4 = DefaultFontSize;
        float fM9699getValueimpl2 = TextUnit.m9699getValueimpl(j3);
        TextUnitKt.m9712checkArithmeticR2X_6o(j4);
        return TextUnitKt.pack(TextUnit.m9697getRawTypeimpl(j4), TextUnit.m9699getValueimpl(j4) * fM9699getValueimpl2);
    }
}
