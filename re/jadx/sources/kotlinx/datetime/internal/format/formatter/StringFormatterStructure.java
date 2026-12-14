package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class StringFormatterStructure<T> implements FormatterStructure<T> {
    public final FunctionReferenceImpl string;

    /* JADX WARN: Multi-variable type inference failed */
    public StringFormatterStructure(Function1<? super T, String> string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.string = (FunctionReferenceImpl) string;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // kotlinx.datetime.internal.format.formatter.FormatterStructure
    public final void format(T t2, Appendable builder, boolean z2) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.append((CharSequence) this.string.invoke(t2));
    }
}
