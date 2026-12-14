package com.withpersona.sdk2.jsonlogic.operations;

import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import com.withpersona.sdk2.jsonlogic.utils.ListUtilsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComparingOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ComparingOperation extends ComparableUnwrapStrategy {
    default boolean compareListOfTwo(List<? extends Object> list, Function2<? super Integer, ? super Integer, Boolean> operator) {
        List<Comparable<?>> comparableList;
        Intrinsics.checkNotNullParameter(operator, "operator");
        if (list != null && (comparableList = AnyUtilsKt.getComparableList(list)) != null) {
            List<Comparable<?>> listUnwrapAsComparable = unwrapAsComparable((Comparable) CollectionsKt___CollectionsKt.firstOrNull((List) comparableList), (Comparable) ListUtilsKt.secondOrNull(comparableList));
            Integer numValueOf = null;
            if (listUnwrapAsComparable != null) {
                List<Comparable<?>> list2 = listUnwrapAsComparable;
                boolean z2 = list2 instanceof Collection;
                if (z2 && list2.isEmpty()) {
                    numValueOf = Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues((Comparable) CollectionsKt___CollectionsKt.firstOrNull((List) listUnwrapAsComparable), (Comparable) ListUtilsKt.secondOrNull(listUnwrapAsComparable)));
                } else {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (((Comparable) it.next()) != null) {
                            if (z2 && list2.isEmpty()) {
                                numValueOf = Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues((Comparable) CollectionsKt___CollectionsKt.firstOrNull((List) listUnwrapAsComparable), (Comparable) ListUtilsKt.secondOrNull(listUnwrapAsComparable)));
                            } else {
                                Iterator<T> it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (((Comparable) it2.next()) == null) {
                                    }
                                }
                                numValueOf = Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues((Comparable) CollectionsKt___CollectionsKt.firstOrNull((List) listUnwrapAsComparable), (Comparable) ListUtilsKt.secondOrNull(listUnwrapAsComparable)));
                            }
                        }
                    }
                    numValueOf = Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues((Comparable) CollectionsKt___CollectionsKt.firstOrNull((List) listUnwrapAsComparable), (Comparable) ListUtilsKt.secondOrNull(listUnwrapAsComparable)));
                }
            }
            if (numValueOf != null) {
                return operator.invoke(Integer.valueOf(numValueOf.intValue()), 0).booleanValue();
            }
        }
        return false;
    }
}
