package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.SignedFormatStructure;

/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SignedFormatter<T> implements FormatterStructure<T> {
    public final SignedFormatStructure.AnonymousClass1 allSubFormatsNegative;
    public final FormatterStructure<T> formatter;

    public SignedFormatter(FormatterStructure formatter, SignedFormatStructure.AnonymousClass1 allSubFormatsNegative) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        Intrinsics.checkNotNullParameter(allSubFormatsNegative, "allSubFormatsNegative");
        this.formatter = formatter;
        this.allSubFormatsNegative = allSubFormatsNegative;
    }

    @Override // kotlinx.datetime.internal.format.formatter.FormatterStructure
    public final void format(T t2, Appendable builder, boolean z2) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Character ch = (z2 || !((Boolean) this.allSubFormatsNegative.invoke(t2)).booleanValue()) ? '+' : '-';
        builder.append(ch.charValue());
        this.formatter.format(t2, builder, z2 || ch.charValue() == '-');
    }
}
