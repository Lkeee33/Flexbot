package kotlin.ranges;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ULong;

/* JADX INFO: compiled from: ULongRange.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ULongRange extends ULongProgression implements ClosedRange<ULong>, OpenEndRange<ULong> {
    public static final Companion Companion = new Companion(0);
    private static final ULongRange EMPTY = new ULongRange(-1, 0);

    /* JADX INFO: compiled from: ULongRange.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/ULongRange$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ULongRange(long j2, long j3) {
        super(j2, j3, 1L);
    }

    @Deprecated
    /* JADX INFO: renamed from: getEndExclusive-s-VKNKU$annotations, reason: not valid java name */
    public static /* synthetic */ void m22674getEndExclusivesVKNKU$annotations() {
    }

    @Override // kotlin.ranges.ClosedRange
    public final /* synthetic */ boolean contains(Comparable comparable) {
        return m22675containsVKZWuLQ(((ULong) comparable).data);
    }

    /* JADX INFO: renamed from: contains-VKZWuLQ, reason: not valid java name */
    public final boolean m22675containsVKZWuLQ(long j2) {
        return Long.compareUnsigned(this.first, j2) <= 0 && Long.compareUnsigned(j2, this.last) <= 0;
    }

    @Override // kotlin.ranges.ULongProgression
    public final boolean equals(Object obj) {
        if (!(obj instanceof ULongRange)) {
            return false;
        }
        if (isEmpty() && ((ULongRange) obj).isEmpty()) {
            return true;
        }
        ULongRange uLongRange = (ULongRange) obj;
        return this.first == uLongRange.first && this.last == uLongRange.last;
    }

    @Override // kotlin.ranges.OpenEndRange
    public final Comparable getEndExclusive() {
        long j2 = this.last;
        if (j2 != -1) {
            return ULong.m21691boximpl(ULong.m21696constructorimpl(ULong.m21696constructorimpl(((long) 1) & 4294967295L) + j2));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getEndInclusive() {
        return ULong.m21691boximpl(this.last);
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getStart() {
        return ULong.m21691boximpl(this.first);
    }

    @Override // kotlin.ranges.ULongProgression
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j2 = this.first;
        int iM21696constructorimpl = ((int) ULong.m21696constructorimpl(j2 ^ ULong.m21696constructorimpl(j2 >>> 32))) * 31;
        long j3 = this.last;
        return iM21696constructorimpl + ((int) ULong.m21696constructorimpl(ULong.m21696constructorimpl(j3 >>> 32) ^ j3));
    }

    @Override // kotlin.ranges.ULongProgression, kotlin.ranges.ClosedRange
    public final boolean isEmpty() {
        return Long.compareUnsigned(this.first, this.last) > 0;
    }

    @Override // kotlin.ranges.ULongProgression
    public final String toString() {
        return ((Object) ULong.m21742toStringimpl(this.first)) + ".." + ((Object) ULong.m21742toStringimpl(this.last));
    }
}
