package kotlinx.datetime.internal.format.formatter;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.MathKt;
import kotlinx.datetime.internal.format.SignedIntFieldFormatDirective$formatter$formatter$1;

/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SignedIntFormatterStructure<T> implements FormatterStructure<T> {
    public final SignedIntFieldFormatDirective$formatter$formatter$1 number;
    public final int zeroPadding;

    public SignedIntFormatterStructure(SignedIntFieldFormatDirective$formatter$formatter$1 number, int i2) {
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
        StringBuilder sb = new StringBuilder();
        int iIntValue = ((Number) this.number.invoke(t2)).intValue();
        if (z2 && iIntValue < 0) {
            iIntValue = -iIntValue;
        }
        if (iIntValue >= MathKt.getPOWERS_OF_TEN()[4]) {
            sb.append('+');
        }
        int iAbs = Math.abs(iIntValue);
        int[] powers_of_ten = MathKt.getPOWERS_OF_TEN();
        int i2 = this.zeroPadding;
        if (iAbs >= powers_of_ten[i2 - 1]) {
            sb.append(iIntValue);
        } else if (iIntValue >= 0) {
            sb.append(iIntValue + MathKt.getPOWERS_OF_TEN()[i2]);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(0), "deleteCharAt(...)");
        } else {
            sb.append(iIntValue - MathKt.getPOWERS_OF_TEN()[i2]);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(1), "deleteCharAt(...)");
        }
        builder.append(sb);
    }
}
