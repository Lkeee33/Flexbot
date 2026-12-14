package kotlin.sequences;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DropSequence<T> implements Sequence<T>, DropTakeSequence<T> {
    public final int count;
    public final Sequence<T> sequence;

    /* JADX INFO: renamed from: kotlin.sequences.DropSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public final Iterator<T> iterator;
        public int left;

        public AnonymousClass1(DropSequence<T> dropSequence) {
            this.iterator = dropSequence.sequence.iterator();
            this.left = dropSequence.count;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Iterator<T> it;
            while (true) {
                int i2 = this.left;
                it = this.iterator;
                if (i2 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.left--;
            }
            return it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            Iterator<T> it;
            while (true) {
                int i2 = this.left;
                it = this.iterator;
                if (i2 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.left--;
            }
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DropSequence(Sequence<? extends T> sequence, int i2) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.sequence = sequence;
        this.count = i2;
        if (i2 < 0) {
            throw new IllegalArgumentException(ArcMode$$ExternalSyntheticOutline0.m('.', i2, "count must be non-negative, but was ").toString());
        }
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence<T> drop(int i2) {
        int i3 = this.count + i2;
        return i3 < 0 ? new DropSequence(this, i2) : new DropSequence(this.sequence, i3);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence<T> take(int i2) {
        int i3 = this.count;
        int i4 = i3 + i2;
        return i4 < 0 ? new TakeSequence(this, i2) : new SubSequence(this.sequence, i3, i4);
    }
}
