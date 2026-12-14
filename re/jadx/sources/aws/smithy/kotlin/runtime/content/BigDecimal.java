package aws.smithy.kotlin.runtime.content;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BigDecimalJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class BigDecimal extends Number implements Comparable<BigDecimal> {
    public final java.math.BigDecimal delegate;

    public BigDecimal(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.delegate = new java.math.BigDecimal(value);
    }

    @Override // java.lang.Number
    public final byte byteValue() {
        return this.delegate.byteValue();
    }

    @Override // java.lang.Comparable
    public final int compareTo(BigDecimal bigDecimal) {
        BigDecimal other = bigDecimal;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.delegate.compareTo(other.delegate);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return this.delegate.doubleValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof BigDecimal) {
            return Intrinsics.areEqual(this.delegate, ((BigDecimal) obj).delegate);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return this.delegate.floatValue();
    }

    @Override // java.lang.Number
    public final int intValue() {
        return this.delegate.intValue();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return this.delegate.longValue();
    }

    @Override // java.lang.Number
    public final short shortValue() {
        return this.delegate.shortValue();
    }
}
