package kotlinx.datetime.internal.format;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.formatter.ConcatenatedFormatter;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.parser.ParserKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes20.dex */
public class ConcatenatedFormatStructure<T> implements FormatStructure<T> {
    public final List<NonConcatenatedFormatStructure<T>> formats;

    /* JADX WARN: Multi-variable type inference failed */
    public ConcatenatedFormatStructure(List<? extends NonConcatenatedFormatStructure<? super T>> formats) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.formats = formats;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ConcatenatedFormatStructure) {
            return Intrinsics.areEqual(this.formats, ((ConcatenatedFormatStructure) obj).formats);
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public FormatterStructure<T> formatter() {
        List<NonConcatenatedFormatStructure<T>> list = this.formats;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((NonConcatenatedFormatStructure) it.next()).formatter());
        }
        return arrayList.size() == 1 ? (FormatterStructure) CollectionsKt___CollectionsKt.single((List) arrayList) : new ConcatenatedFormatter(arrayList);
    }

    public final int hashCode() {
        return this.formats.hashCode();
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public ParserStructure<T> parser() {
        List<NonConcatenatedFormatStructure<T>> list = this.formats;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((NonConcatenatedFormatStructure) it.next()).parser());
        }
        return ParserKt.concat(arrayList);
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', CollectionsKt___CollectionsKt.joinToString$default(this.formats, ", ", null, null, 0, null, null, 62, null), new StringBuilder("ConcatenatedFormatStructure("));
    }
}
