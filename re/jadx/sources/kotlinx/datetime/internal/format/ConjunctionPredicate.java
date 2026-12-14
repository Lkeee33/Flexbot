package kotlinx.datetime.internal.format;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Predicate.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConjunctionPredicate<T> implements Predicate<T> {
    public final List<Predicate<T>> predicates;

    /* JADX WARN: Multi-variable type inference failed */
    public ConjunctionPredicate(List<? extends Predicate<? super T>> predicates) {
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        this.predicates = predicates;
    }

    @Override // kotlinx.datetime.internal.format.Predicate
    public final boolean test(T t2) {
        List<Predicate<T>> list = this.predicates;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Predicate) it.next()).test(t2)) {
                return false;
            }
        }
        return true;
    }
}
