package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DistinctIterator<T, K> extends AbstractIterator<T> {
    public final Function1<T, K> keySelector;
    public final HashSet<K> observed;
    public final Iterator<T> source;

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctIterator(Iterator<? extends T> source, Function1<? super T, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        this.source = source;
        this.keySelector = keySelector;
        this.observed = new HashSet<>();
    }

    @Override // kotlin.collections.AbstractIterator
    public final void computeNext() {
        T next;
        do {
            Iterator<T> it = this.source;
            if (!it.hasNext()) {
                this.state = 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.observed.add(this.keySelector.invoke(next)));
        this.nextValue = next;
        this.state = 1;
    }
}
