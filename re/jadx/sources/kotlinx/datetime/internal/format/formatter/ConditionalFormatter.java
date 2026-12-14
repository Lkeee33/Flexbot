package kotlinx.datetime.internal.format.formatter;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConditionalFormatter<T> implements FormatterStructure<T> {
    public final List<Pair<Function1<T, Boolean>, FormatterStructure<T>>> formatters;

    /* JADX WARN: Multi-variable type inference failed */
    public ConditionalFormatter(List<? extends Pair<? extends Function1<? super T, Boolean>, ? extends FormatterStructure<? super T>>> formatters) {
        Intrinsics.checkNotNullParameter(formatters, "formatters");
        this.formatters = formatters;
    }

    @Override // kotlinx.datetime.internal.format.formatter.FormatterStructure
    public final void format(T t2, Appendable builder, boolean z2) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        for (Pair<Function1<T, Boolean>, FormatterStructure<T>> pair : this.formatters) {
            Function1<T, Boolean> function1 = pair.first;
            FormatterStructure<T> formatterStructure = pair.second;
            if (function1.invoke(t2).booleanValue()) {
                formatterStructure.format(t2, builder, z2);
                return;
            }
        }
    }
}
