package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FlatteningSequence<T, R, E> implements Sequence<E> {
    public final Function1<R, Iterator<E>> iterator;
    public final Sequence<T> sequence;
    public final Function1<T, R> transformer;

    /* JADX INFO: renamed from: kotlin.sequences.FlatteningSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class AnonymousClass1 implements Iterator<E>, KMappedMarker {
        public Iterator<? extends E> itemIterator;
        public final Iterator<T> iterator;
        public int state;
        public final /* synthetic */ FlatteningSequence<T, R, E> this$0;

        public AnonymousClass1(FlatteningSequence<T, R, E> flatteningSequence) {
            this.this$0 = flatteningSequence;
            this.iterator = flatteningSequence.sequence.iterator();
        }

        public final boolean ensureItemIterator() {
            Iterator<? extends E> it;
            Iterator<? extends E> it2 = this.itemIterator;
            if (it2 != null && it2.hasNext()) {
                this.state = 1;
                return true;
            }
            do {
                Iterator<T> it3 = this.iterator;
                if (!it3.hasNext()) {
                    this.state = 2;
                    this.itemIterator = null;
                    return false;
                }
                T next = it3.next();
                FlatteningSequence<T, R, E> flatteningSequence = this.this$0;
                it = (Iterator) flatteningSequence.iterator.invoke(flatteningSequence.transformer.invoke(next));
            } while (!it.hasNext());
            this.itemIterator = it;
            this.state = 1;
            return true;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i2 = this.state;
            if (i2 == 1) {
                return true;
            }
            if (i2 == 2) {
                return false;
            }
            return ensureItemIterator();
        }

        @Override // java.util.Iterator
        public final E next() {
            int i2 = this.state;
            if (i2 == 2) {
                throw new NoSuchElementException();
            }
            if (i2 == 0 && !ensureItemIterator()) {
                throw new NoSuchElementException();
            }
            this.state = 0;
            Iterator<? extends E> it = this.itemIterator;
            Intrinsics.checkNotNull(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlatteningSequence(Sequence<? extends T> sequence, Function1<? super T, ? extends R> transformer, Function1<? super R, ? extends Iterator<? extends E>> iterator) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.sequence = sequence;
        this.transformer = transformer;
        this.iterator = iterator;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator<E> iterator() {
        return new AnonymousClass1(this);
    }
}
