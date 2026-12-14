package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.parser.ParserStructure;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class BasicFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    public final FieldFormatDirective<T> directive;

    /* JADX WARN: Multi-variable type inference failed */
    public BasicFormatStructure(FieldFormatDirective<? super T> directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        this.directive = directive;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof BasicFormatStructure) {
            return Intrinsics.areEqual(this.directive, ((BasicFormatStructure) obj).directive);
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public final FormatterStructure<T> formatter() {
        return this.directive.formatter();
    }

    public final int hashCode() {
        return this.directive.hashCode();
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public final ParserStructure<T> parser() {
        return this.directive.parser();
    }

    public final String toString() {
        return "BasicFormatStructure(" + this.directive + ')';
    }
}
