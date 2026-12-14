package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConstantStringFormatterStructure<T> implements FormatterStructure<T> {
    public final String string;

    public ConstantStringFormatterStructure(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.string = string;
    }

    @Override // kotlinx.datetime.internal.format.formatter.FormatterStructure
    public final void format(T t2, Appendable builder, boolean z2) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.append(this.string);
    }
}
