package kotlinx.datetime.internal.format;

import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.parser.ParserStructure;

/* JADX INFO: compiled from: FieldFormatDirective.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface FieldFormatDirective<Target> {
    FormatterStructure<Target> formatter();

    String getBuilderRepresentation();

    FieldSpec<Target, ?> getField();

    ParserStructure<Target> parser();
}
