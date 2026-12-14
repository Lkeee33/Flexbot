package aws.smithy.kotlin.runtime.collections.views;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetView.kt */
/* JADX INFO: loaded from: classes22.dex */
public class SetView<Src, Dest> extends CollectionView<Src, Dest> implements Set<Dest> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetView(Set<? extends Src> src, Function1<? super Src, ? extends Dest> src2Dest, Function1<? super Dest, ? extends Src> dest2Src) {
        super(src, src2Dest, dest2Src);
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(src2Dest, "src2Dest");
        Intrinsics.checkNotNullParameter(dest2Src, "dest2Src");
    }
}
