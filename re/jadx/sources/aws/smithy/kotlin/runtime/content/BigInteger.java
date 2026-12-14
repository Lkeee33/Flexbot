package aws.smithy.kotlin.runtime.content;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BigIntegerJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class BigInteger extends Number implements Comparable<BigInteger> {
    public final java.math.BigInteger delegate;

    public BigInteger(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.delegate = new java.math.BigInteger(value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BigInteger(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        String string = new java.math.BigInteger(bytes).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this(string);
    }

    @Override // java.lang.Number
    public final byte byteValue() {
        return this.delegate.byteValue();
    }

    @Override // java.lang.Comparable
    public final int compareTo(BigInteger bigInteger) {
        BigInteger other = bigInteger;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.delegate.compareTo(other.delegate);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return this.delegate.doubleValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof BigInteger) {
            return Intrinsics.areEqual(this.delegate, ((BigInteger) obj).delegate);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return this.delegate.floatValue();
    }

    public final int hashCode() {
        return this.delegate.hashCode();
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

    public final String toString() {
        String string = this.delegate.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
