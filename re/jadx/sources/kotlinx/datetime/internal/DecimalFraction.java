package kotlinx.datetime.internal;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: math.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DecimalFraction implements Comparable<DecimalFraction> {
    public final int digits;
    public final int fractionalPart;

    public DecimalFraction(int i2, int i3) {
        this.fractionalPart = i2;
        this.digits = i3;
        if (i3 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i3, "Digits must be non-negative, but was ").toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(DecimalFraction decimalFraction) {
        DecimalFraction other = decimalFraction;
        Intrinsics.checkNotNullParameter(other, "other");
        int iMax = Math.max(this.digits, other.digits);
        return Intrinsics.compare(fractionalPartWithNDigits(iMax), other.fractionalPartWithNDigits(iMax));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DecimalFraction)) {
            return false;
        }
        DecimalFraction other = (DecimalFraction) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        int iMax = Math.max(this.digits, other.digits);
        return Intrinsics.compare(fractionalPartWithNDigits(iMax), other.fractionalPartWithNDigits(iMax)) == 0;
    }

    public final int fractionalPartWithNDigits(int i2) {
        int i3 = this.fractionalPart;
        int i4 = this.digits;
        if (i2 == i4) {
            return i3;
        }
        return i2 > i4 ? i3 * MathKt.getPOWERS_OF_TEN()[i2 - i4] : i3 / MathKt.getPOWERS_OF_TEN()[i4 - i2];
    }

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i2 = MathKt.getPOWERS_OF_TEN()[this.digits];
        int i3 = this.fractionalPart;
        sb.append(i3 / i2);
        sb.append('.');
        sb.append(StringsKt__StringsKt.removePrefix(String.valueOf((i3 % i2) + i2), (CharSequence) "1"));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
