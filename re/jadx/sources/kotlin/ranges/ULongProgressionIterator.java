package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ULong;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: ULongRange.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ULongProgressionIterator implements Iterator<ULong>, KMappedMarker {
    public final long finalElement;
    public boolean hasNext;
    public long next;
    public final long step;

    public ULongProgressionIterator(long j2, long j3, long j4) {
        this.finalElement = j3;
        boolean z2 = false;
        if (j4 <= 0 ? Long.compareUnsigned(j2, j3) >= 0 : Long.compareUnsigned(j2, j3) <= 0) {
            z2 = true;
        }
        this.hasNext = z2;
        this.step = ULong.m21696constructorimpl(j4);
        this.next = this.hasNext ? j2 : j3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public final ULong next() {
        long j2 = this.next;
        if (j2 != this.finalElement) {
            this.next = ULong.m21696constructorimpl(this.step + j2);
        } else {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            this.hasNext = false;
        }
        return ULong.m21691boximpl(j2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
