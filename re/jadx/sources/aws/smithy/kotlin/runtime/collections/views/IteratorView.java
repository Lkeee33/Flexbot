package aws.smithy.kotlin.runtime.collections.views;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: IteratorView.kt */
/* JADX INFO: loaded from: classes22.dex */
public class IteratorView<Src, Dest> implements Iterator<Dest>, KMappedMarker {
    public final Iterator<Src> src;
    public final Function1<Src, Dest> src2Dest;

    /* JADX WARN: Multi-variable type inference failed */
    public IteratorView(Iterator<? extends Src> src, Function1<? super Src, ? extends Dest> src2Dest) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(src2Dest, "src2Dest");
        this.src = src;
        this.src2Dest = src2Dest;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.src.hasNext();
    }

    @Override // java.util.Iterator
    public final Dest next() {
        return this.src2Dest.invoke(this.src.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
