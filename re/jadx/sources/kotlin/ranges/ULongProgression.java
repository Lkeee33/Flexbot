package kotlin.ranges;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.internal.UProgressionUtilKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: ULongRange.kt */
/* JADX INFO: loaded from: classes20.dex */
public class ULongProgression implements Iterable<ULong>, KMappedMarker {
    public static final Companion Companion = new Companion(0);
    public final long first;
    public final long last;
    public final long step;

    /* JADX INFO: compiled from: ULongRange.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/ULongProgression$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ULongProgression(long j2, long j3, long j4) {
        if (j4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j4 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.first = j2;
        this.last = UProgressionUtilKt.m22660getProgressionLastElement7ftBX0g(j2, j3, j4);
        this.step = j4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ULongProgression)) {
            return false;
        }
        if (isEmpty() && ((ULongProgression) obj).isEmpty()) {
            return true;
        }
        ULongProgression uLongProgression = (ULongProgression) obj;
        return this.first == uLongProgression.first && this.last == uLongProgression.last && this.step == uLongProgression.step;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j2 = this.first;
        int iM21696constructorimpl = ((int) ULong.m21696constructorimpl(j2 ^ ULong.m21696constructorimpl(j2 >>> 32))) * 31;
        long j3 = this.last;
        int iM21696constructorimpl2 = (iM21696constructorimpl + ((int) ULong.m21696constructorimpl(j3 ^ ULong.m21696constructorimpl(j3 >>> 32)))) * 31;
        long j4 = this.step;
        return iM21696constructorimpl2 + ((int) ((j4 >>> 32) ^ j4));
    }

    public boolean isEmpty() {
        long j2 = this.step;
        int iCompareUnsigned = Long.compareUnsigned(this.first, this.last);
        if (j2 > 0) {
            return iCompareUnsigned > 0;
        }
        return iCompareUnsigned < 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<ULong> iterator() {
        return new ULongProgressionIterator(this.first, this.last, this.step);
    }

    public String toString() {
        StringBuilder sb;
        long j2 = this.step;
        long j3 = this.last;
        long j4 = this.first;
        if (j2 > 0) {
            sb = new StringBuilder();
            sb.append((Object) ULong.m21742toStringimpl(j4));
            sb.append("..");
            sb.append((Object) ULong.m21742toStringimpl(j3));
            sb.append(" step ");
            sb.append(j2);
        } else {
            sb = new StringBuilder();
            sb.append((Object) ULong.m21742toStringimpl(j4));
            sb.append(" downTo ");
            sb.append((Object) ULong.m21742toStringimpl(j3));
            sb.append(" step ");
            sb.append(-j2);
        }
        return sb.toString();
    }
}
