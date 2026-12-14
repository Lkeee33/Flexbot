package kotlin.ranges;

/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class OpenEndFloatRange implements OpenEndRange<Float> {
    public final float _endExclusive;
    public final float _start;

    public OpenEndFloatRange(float f2, float f3) {
        this._start = f2;
        this._endExclusive = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.OpenEndRange
    public final boolean contains(Comparable comparable) {
        float fFloatValue = ((Number) comparable).floatValue();
        return fFloatValue >= this._start && fFloatValue < this._endExclusive;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OpenEndFloatRange)) {
            return false;
        }
        float f2 = this._start;
        float f3 = this._endExclusive;
        if (f2 >= f3) {
            OpenEndFloatRange openEndFloatRange = (OpenEndFloatRange) obj;
            if (openEndFloatRange._start >= openEndFloatRange._endExclusive) {
                return true;
            }
        }
        OpenEndFloatRange openEndFloatRange2 = (OpenEndFloatRange) obj;
        return f2 == openEndFloatRange2._start && f3 == openEndFloatRange2._endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public final Comparable getEndExclusive() {
        return Float.valueOf(this._endExclusive);
    }

    @Override // kotlin.ranges.OpenEndRange
    public final Comparable getStart() {
        return Float.valueOf(this._start);
    }

    public final int hashCode() {
        float f2 = this._start;
        float f3 = this._endExclusive;
        if (f2 >= f3) {
            return -1;
        }
        return Float.hashCode(f3) + (Float.hashCode(f2) * 31);
    }

    public final String toString() {
        return this._start + "..<" + this._endExclusive;
    }
}
