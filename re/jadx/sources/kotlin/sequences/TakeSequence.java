package kotlin.sequences;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class TakeSequence<T> implements Sequence<T>, DropTakeSequence<T> {
    public final int count;
    public final Sequence<T> sequence;

    /* JADX INFO: renamed from: kotlin.sequences.TakeSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public final Iterator<T> iterator;
        public int left;

        public AnonymousClass1(TakeSequence<T> takeSequence) {
            this.left = takeSequence.count;
            this.iterator = takeSequence.sequence.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.left > 0 && this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            int i2 = this.left;
            if (i2 == 0) {
                throw new NoSuchElementException();
            }
            this.left = i2 - 1;
            return this.iterator.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TakeSequence(Sequence<? extends T> sequence, int i2) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.sequence = sequence;
        this.count = i2;
        if (i2 < 0) {
            throw new IllegalArgumentException(ArcMode$$ExternalSyntheticOutline0.m('.', i2, "count must be non-negative, but was ").toString());
        }
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence<T> drop(int i2) {
        int i3 = this.count;
        return i2 >= i3 ? SequencesKt__SequencesKt.emptySequence() : new SubSequence(this.sequence, i2, i3);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence<T> take(int i2) {
        return i2 >= this.count ? this : new TakeSequence(this.sequence, i2);
    }
}
