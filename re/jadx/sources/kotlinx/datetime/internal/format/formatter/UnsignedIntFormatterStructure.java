package kotlinx.datetime.internal.format.formatter;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective$formatter$formatter$1;

/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UnsignedIntFormatterStructure<T> implements FormatterStructure<T> {
    public final UnsignedIntFieldFormatDirective$formatter$formatter$1 number;
    public final int zeroPadding;

    public UnsignedIntFormatterStructure(UnsignedIntFieldFormatDirective$formatter$formatter$1 number, int i2) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.number = number;
        this.zeroPadding = i2;
        if (i2 < 0) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "The minimum number of digits (", ") is negative").toString());
        }
        if (i2 > 9) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "The minimum number of digits (", ") exceeds the length of an Int").toString());
        }
    }

    @Override // kotlinx.datetime.internal.format.formatter.FormatterStructure
    public final void format(T t2, Appendable builder, boolean z2) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        String strValueOf = String.valueOf(((Number) this.number.invoke(t2)).intValue());
        int length = this.zeroPadding - strValueOf.length();
        for (int i2 = 0; i2 < length; i2++) {
            builder.append('0');
        }
        builder.append(strValueOf);
    }
}
