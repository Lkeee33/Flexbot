package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Predicate.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ComparisonPredicate<T, E> implements Predicate<T> {
    public final E expectedValue;
    public final OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 getter;

    /* JADX WARN: Multi-variable type inference failed */
    public ComparisonPredicate(Object obj, OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.expectedValue = obj;
        this.getter = getter;
    }

    @Override // kotlinx.datetime.internal.format.Predicate
    public final boolean test(T t2) {
        return Intrinsics.areEqual(this.getter.invoke(t2), this.expectedValue);
    }
}
