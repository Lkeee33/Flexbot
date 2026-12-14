package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UInt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: UIntRange.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UIntProgressionIterator implements Iterator<UInt>, KMappedMarker {
    public final int finalElement;
    public boolean hasNext;
    public int next;
    public final int step;

    public UIntProgressionIterator(int i2, int i3, int i4) {
        this.finalElement = i3;
        boolean z2 = false;
        int iCompareUnsigned = Integer.compareUnsigned(i2, i3);
        if (i4 <= 0 ? iCompareUnsigned >= 0 : iCompareUnsigned <= 0) {
            z2 = true;
        }
        this.hasNext = z2;
        this.step = UInt.m21624constructorimpl(i4);
        this.next = this.hasNext ? i2 : i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public final UInt next() {
        int i2 = this.next;
        if (i2 != this.finalElement) {
            this.next = UInt.m21624constructorimpl(this.step + i2);
        } else {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            this.hasNext = false;
        }
        return UInt.m21619boximpl(i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
