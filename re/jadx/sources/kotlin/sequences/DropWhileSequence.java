package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DropWhileSequence<T> implements Sequence<T> {
    public final Function1<T, Boolean> predicate;
    public final Sequence<T> sequence;

    /* JADX INFO: renamed from: kotlin.sequences.DropWhileSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public int dropState = -1;
        public final Iterator<T> iterator;
        public T nextItem;
        public final /* synthetic */ DropWhileSequence<T> this$0;

        public AnonymousClass1(DropWhileSequence<T> dropWhileSequence) {
            this.this$0 = dropWhileSequence;
            this.iterator = dropWhileSequence.sequence.iterator();
        }

        public final void drop$2() {
            T next;
            do {
                Iterator<T> it = this.iterator;
                if (!it.hasNext()) {
                    this.dropState = 0;
                    return;
                }
                next = it.next();
            } while (((Boolean) this.this$0.predicate.invoke(next)).booleanValue());
            this.nextItem = next;
            this.dropState = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.dropState == -1) {
                drop$2();
            }
            return this.dropState == 1 || this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.dropState == -1) {
                drop$2();
            }
            if (this.dropState != 1) {
                return this.iterator.next();
            }
            T t2 = this.nextItem;
            this.nextItem = null;
            this.dropState = 0;
            return t2;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DropWhileSequence(Sequence<? extends T> sequence, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.sequence = sequence;
        this.predicate = predicate;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }
}
