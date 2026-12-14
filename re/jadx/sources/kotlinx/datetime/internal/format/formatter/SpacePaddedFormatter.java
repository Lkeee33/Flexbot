package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SpacePaddedFormatter<T> implements FormatterStructure<T> {
    public final FormatterStructure<T> formatter;
    public final int padding;

    /* JADX WARN: Multi-variable type inference failed */
    public SpacePaddedFormatter(FormatterStructure<? super T> formatter, int i2) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        this.formatter = formatter;
        this.padding = i2;
    }

    @Override // kotlinx.datetime.internal.format.formatter.FormatterStructure
    public final void format(T t2, Appendable builder, boolean z2) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        StringBuilder sb = new StringBuilder();
        this.formatter.format(t2, sb, z2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "let(...)");
        int length = this.padding - string.length();
        for (int i2 = 0; i2 < length; i2++) {
            builder.append(' ');
        }
        builder.append(string);
    }
}
