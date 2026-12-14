package aws.smithy.kotlin.runtime.collections.views;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: MutableIteratorView.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MutableIteratorView<Src, Dest> extends IteratorView<Src, Dest> implements KMutableIterator {
    public final Iterator<Src> src;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MutableIteratorView(Iterator<? extends Src> src, Function1<? super Src, ? extends Dest> src2Dest) {
        super(src, src2Dest);
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(src2Dest, "src2Dest");
        this.src = src;
    }

    @Override // aws.smithy.kotlin.runtime.collections.views.IteratorView, java.util.Iterator
    public final void remove() {
        this.src.remove();
    }
}
