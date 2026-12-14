package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SequencesKt__SequencesKt$sequenceOf$1$1<T> implements Iterator<T>, KMappedMarker {
    public final /* synthetic */ T $element;
    public boolean _hasNext = true;

    public SequencesKt__SequencesKt$sequenceOf$1$1(T t2) {
        this.$element = t2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this._hasNext;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!this._hasNext) {
            throw new NoSuchElementException();
        }
        this._hasNext = false;
        return this.$element;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
