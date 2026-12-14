package o;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes20.dex */
public abstract class d {
    public static final Object a(c cVar) throws n {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar instanceof b) {
            return ((b) cVar).f9023a;
        }
        if (cVar instanceof a) {
            throw ((a) cVar).f9022a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
