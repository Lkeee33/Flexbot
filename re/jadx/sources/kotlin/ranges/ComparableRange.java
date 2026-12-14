package kotlin.ranges;

import java.lang.Comparable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ComparableRange<T extends Comparable<? super T>> implements ClosedRange<T> {
    public final T endInclusive;
    public final T start;

    public ComparableRange(T start, T endInclusive) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(endInclusive, "endInclusive");
        this.start = start;
        this.endInclusive = endInclusive;
    }

    @Override // kotlin.ranges.ClosedRange
    public final /* bridge */ boolean contains(T t2) {
        return ClosedRange.DefaultImpls.contains(this, t2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComparableRange)) {
            return false;
        }
        if (ClosedRange.DefaultImpls.isEmpty(this) && ClosedRange.DefaultImpls.isEmpty((ComparableRange) obj)) {
            return true;
        }
        ComparableRange comparableRange = (ComparableRange) obj;
        return Intrinsics.areEqual(this.start, comparableRange.start) && Intrinsics.areEqual(this.endInclusive, comparableRange.endInclusive);
    }

    @Override // kotlin.ranges.ClosedRange
    public final T getEndInclusive() {
        return this.endInclusive;
    }

    @Override // kotlin.ranges.ClosedRange
    public final T getStart() {
        return this.start;
    }

    public final int hashCode() {
        if (ClosedRange.DefaultImpls.isEmpty(this)) {
            return -1;
        }
        return this.endInclusive.hashCode() + (this.start.hashCode() * 31);
    }

    @Override // kotlin.ranges.ClosedRange
    public final /* bridge */ boolean isEmpty() {
        return ClosedRange.DefaultImpls.isEmpty(this);
    }

    public final String toString() {
        return this.start + ".." + this.endInclusive;
    }
}
