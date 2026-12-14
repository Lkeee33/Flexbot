package kotlinx.datetime.internal.format;

import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.parser.ParserStructure;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface FormatStructure<T> {
    FormatterStructure<T> formatter();

    ParserStructure<T> parser();
}
