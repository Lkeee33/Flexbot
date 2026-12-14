package kotlinx.datetime.internal.format.formatter;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConcatenatedFormatter<T> implements FormatterStructure<T> {
    public final ArrayList formatters;

    public ConcatenatedFormatter(ArrayList formatters) {
        Intrinsics.checkNotNullParameter(formatters, "formatters");
        this.formatters = formatters;
    }

    @Override // kotlinx.datetime.internal.format.formatter.FormatterStructure
    public final void format(T t2, Appendable builder, boolean z2) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Iterator it = this.formatters.iterator();
        while (it.hasNext()) {
            ((FormatterStructure) it.next()).format(t2, builder, z2);
        }
    }
}
