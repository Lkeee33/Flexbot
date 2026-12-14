package org.jetbrains.kotlinx.multik.ndarray.data;

import kotlin.Metadata;
import kotlin.ranges.ClosedRange;

/* JADX INFO: compiled from: Slice.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class Slice implements Indexing, ClosedRange<Integer> {
    public static final Companion Companion = new Companion(0);
    public final int _start;
    public final int _stop;
    public final int step;

    /* JADX INFO: compiled from: Slice.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/data/Slice$Companion;", "", "()V", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Slice(int i2, int i3, int i4) {
        if (i4 == 0 && i2 != 0 && i3 != 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i4 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this._start = i2;
        this._stop = i3;
        if (i4 < 0) {
            throw new IllegalArgumentException("Step must be positive.");
        }
        this.step = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedRange
    public final boolean contains(Comparable comparable) {
        int iIntValue = ((Number) comparable).intValue();
        return iIntValue <= this._stop && this._start <= iIntValue;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Slice)) {
            return false;
        }
        if (ClosedRange.DefaultImpls.isEmpty(this) && ClosedRange.DefaultImpls.isEmpty((Slice) obj)) {
            return true;
        }
        Slice slice = (Slice) obj;
        return this._start == slice._start && this._stop == slice._stop && this.step == slice.step;
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getEndInclusive() {
        return Integer.valueOf(this._stop);
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getStart() {
        return Integer.valueOf(this._start);
    }

    public final int hashCode() {
        if (ClosedRange.DefaultImpls.isEmpty(this)) {
            return -1;
        }
        return (this._start * 31) + this._stop + this.step;
    }

    @Override // kotlin.ranges.ClosedRange
    public final boolean isEmpty() {
        return ClosedRange.DefaultImpls.isEmpty(this);
    }

    public final String toString() {
        return this._start + ".." + this._stop + ".." + this.step;
    }
}
