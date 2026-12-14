package kotlin.sequences;

import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SubSequence<T> implements Sequence<T>, DropTakeSequence<T> {
    public final int endIndex;
    public final Sequence<T> sequence;
    public final int startIndex;

    /* JADX INFO: renamed from: kotlin.sequences.SubSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public final Iterator<T> iterator;
        public int position;
        public final /* synthetic */ SubSequence<T> this$0;

        public AnonymousClass1(SubSequence<T> subSequence) {
            this.this$0 = subSequence;
            this.iterator = subSequence.sequence.iterator();
        }

        public final void drop$3() {
            while (this.position < this.this$0.startIndex) {
                Iterator<T> it = this.iterator;
                if (!it.hasNext()) {
                    return;
                }
                it.next();
                this.position++;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            drop$3();
            return this.position < this.this$0.endIndex && this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            drop$3();
            if (this.position >= this.this$0.endIndex) {
                throw new NoSuchElementException();
            }
            this.position++;
            return this.iterator.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubSequence(Sequence<? extends T> sequence, int i2, int i3) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.sequence = sequence;
        this.startIndex = i2;
        this.endIndex = i3;
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "startIndex should be non-negative, but is ").toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i3, "endIndex should be non-negative, but is ").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i3, i2, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence<T> drop(int i2) {
        int i3 = this.endIndex;
        int i4 = this.startIndex;
        return i2 >= i3 - i4 ? SequencesKt__SequencesKt.emptySequence() : new SubSequence(this.sequence, i4 + i2, i3);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence<T> take(int i2) {
        int i3 = this.endIndex;
        int i4 = this.startIndex;
        return i2 >= i3 - i4 ? this : new SubSequence(this.sequence, i4, i2 + i4);
    }
}
