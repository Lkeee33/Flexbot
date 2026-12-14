package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class GeneratorSequence<T> implements Sequence<T> {
    public final Function0<T> getInitialValue;
    public final Function1<T, T> getNextValue;

    /* JADX INFO: renamed from: kotlin.sequences.GeneratorSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public T nextItem;
        public int nextState = -2;
        public final /* synthetic */ GeneratorSequence<T> this$0;

        public AnonymousClass1(GeneratorSequence<T> generatorSequence) {
            this.this$0 = generatorSequence;
        }

        public final void calcNext$1() {
            T t2;
            int i2 = this.nextState;
            GeneratorSequence<T> generatorSequence = this.this$0;
            if (i2 == -2) {
                t2 = (T) generatorSequence.getInitialValue.invoke();
            } else {
                Function1 function1 = generatorSequence.getNextValue;
                T t3 = this.nextItem;
                Intrinsics.checkNotNull(t3);
                t2 = (T) function1.invoke(t3);
            }
            this.nextItem = t2;
            this.nextState = t2 == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.nextState < 0) {
                calcNext$1();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.nextState < 0) {
                calcNext$1();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            T t2 = this.nextItem;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.nextState = -1;
            return t2;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeneratorSequence(Function0<? extends T> getInitialValue, Function1<? super T, ? extends T> getNextValue) {
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.getInitialValue = getInitialValue;
        this.getNextValue = getNextValue;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }
}
