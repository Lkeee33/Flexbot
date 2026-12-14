package kotlin.ranges;

import java.lang.Comparable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ComparableOpenEndRange<T extends Comparable<? super T>> implements OpenEndRange<T> {
    public final T endExclusive;
    public final T start;

    public ComparableOpenEndRange(T start, T endExclusive) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(endExclusive, "endExclusive");
        this.start = start;
        this.endExclusive = endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public final /* bridge */ boolean contains(T t2) {
        return OpenEndRange.DefaultImpls.contains(this, t2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComparableOpenEndRange)) {
            return false;
        }
        if (OpenEndRange.DefaultImpls.isEmpty(this) && OpenEndRange.DefaultImpls.isEmpty((ComparableOpenEndRange) obj)) {
            return true;
        }
        ComparableOpenEndRange comparableOpenEndRange = (ComparableOpenEndRange) obj;
        return Intrinsics.areEqual(this.start, comparableOpenEndRange.start) && Intrinsics.areEqual(this.endExclusive, comparableOpenEndRange.endExclusive);
    }

    @Override // kotlin.ranges.OpenEndRange
    public final T getEndExclusive() {
        return this.endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public final T getStart() {
        return this.start;
    }

    public final int hashCode() {
        if (OpenEndRange.DefaultImpls.isEmpty(this)) {
            return -1;
        }
        return this.endExclusive.hashCode() + (this.start.hashCode() * 31);
    }

    public final String toString() {
        return this.start + "..<" + this.endExclusive;
    }
}
