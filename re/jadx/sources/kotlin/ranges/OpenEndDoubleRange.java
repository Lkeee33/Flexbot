package kotlin.ranges;

/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class OpenEndDoubleRange implements OpenEndRange<Double> {
    public final double _endExclusive;
    public final double _start;

    public OpenEndDoubleRange(double d2, double d3) {
        this._start = d2;
        this._endExclusive = d3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.OpenEndRange
    public final boolean contains(Comparable comparable) {
        double dDoubleValue = ((Number) comparable).doubleValue();
        return dDoubleValue >= this._start && dDoubleValue < this._endExclusive;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OpenEndDoubleRange)) {
            return false;
        }
        double d2 = this._start;
        double d3 = this._endExclusive;
        if (d2 >= d3) {
            OpenEndDoubleRange openEndDoubleRange = (OpenEndDoubleRange) obj;
            if (openEndDoubleRange._start >= openEndDoubleRange._endExclusive) {
                return true;
            }
        }
        OpenEndDoubleRange openEndDoubleRange2 = (OpenEndDoubleRange) obj;
        return d2 == openEndDoubleRange2._start && d3 == openEndDoubleRange2._endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public final Comparable getEndExclusive() {
        return Double.valueOf(this._endExclusive);
    }

    @Override // kotlin.ranges.OpenEndRange
    public final Comparable getStart() {
        return Double.valueOf(this._start);
    }

    public final int hashCode() {
        double d2 = this._start;
        double d3 = this._endExclusive;
        if (d2 >= d3) {
            return -1;
        }
        return Double.hashCode(d3) + (Double.hashCode(d2) * 31);
    }

    public final String toString() {
        return this._start + "..<" + this._endExclusive;
    }
}
