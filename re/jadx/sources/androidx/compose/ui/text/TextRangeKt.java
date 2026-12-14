package androidx.compose.ui.text;

import androidx.compose.ui.text.internal.InlineClassHelperKt;
import kotlin.Metadata;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: TextRange.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000b\u001a\u0013\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\r\u001a!\u0010\u000e\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¨\u0006\u0015"}, d2 = {"substring", "", "", "range", "Landroidx/compose/ui/text/TextRange;", "substring-FDrldGo", "(Ljava/lang/CharSequence;J)Ljava/lang/String;", "TextRange", "start", "", "end", "(II)J", "index", "(I)J", "coerceIn", "minimumValue", "maximumValue", "coerceIn-8ffj60Q", "(JII)J", "packWithCheck", "", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TextRangeKt {
    public static final long TextRange(int i2) {
        return TextRange(i2, i2);
    }

    public static final long TextRange(int i2, int i3) {
        return TextRange.m8898constructorimpl(packWithCheck(i2, i3));
    }

    /* JADX INFO: renamed from: coerceIn-8ffj60Q, reason: not valid java name */
    public static final long m8915coerceIn8ffj60Q(long j2, int i2, int i3) {
        int iM8909getStartimpl = TextRange.m8909getStartimpl(j2);
        if (iM8909getStartimpl < i2) {
            iM8909getStartimpl = i2;
        }
        if (iM8909getStartimpl > i3) {
            iM8909getStartimpl = i3;
        }
        int iM8904getEndimpl = TextRange.m8904getEndimpl(j2);
        if (iM8904getEndimpl >= i2) {
            i2 = iM8904getEndimpl;
        }
        if (i2 <= i3) {
            i3 = i2;
        }
        return (iM8909getStartimpl == TextRange.m8909getStartimpl(j2) && i3 == TextRange.m8904getEndimpl(j2)) ? j2 : TextRange(iM8909getStartimpl, i3);
    }

    private static final long packWithCheck(int i2, int i3) {
        if (!(i2 >= 0 && i3 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("start and end cannot be negative. [start: " + i2 + ", end: " + i3 + AbstractJsonLexerKt.END_LIST);
        }
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    /* JADX INFO: renamed from: substring-FDrldGo, reason: not valid java name */
    public static final String m8916substringFDrldGo(CharSequence charSequence, long j2) {
        return charSequence.subSequence(TextRange.m8907getMinimpl(j2), TextRange.m8906getMaximpl(j2)).toString();
    }
}
