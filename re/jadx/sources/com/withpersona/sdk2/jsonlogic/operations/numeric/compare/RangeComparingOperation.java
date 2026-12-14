package com.withpersona.sdk2.jsonlogic.operations.numeric.compare;

import com.withpersona.sdk2.jsonlogic.operations.ComparingOperation;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import com.withpersona.sdk2.jsonlogic.utils.ListUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RangeComparingOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface RangeComparingOperation extends ComparingOperation {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean compareOrBetween(List<? extends Object> list, Function2<? super Integer, ? super Integer, Boolean> operator) {
        List<Comparable<?>> comparableList;
        Intrinsics.checkNotNullParameter(operator, "operator");
        if (list != null && (comparableList = AnyUtilsKt.getComparableList(list)) != null) {
            if (comparableList.size() == 2) {
                return compareListOfTwo(comparableList, operator);
            }
            if (comparableList.size() > 2) {
                boolean zCompareListOfTwo = compareListOfTwo(CollectionsKt__CollectionsKt.listOf((Object[]) new Comparable[]{CollectionsKt___CollectionsKt.firstOrNull((List) comparableList), ListUtilsKt.secondOrNull(comparableList)}), operator);
                boolean zCompareListOfTwo2 = compareListOfTwo(CollectionsKt__CollectionsKt.listOf((Object[]) new Comparable[]{ListUtilsKt.secondOrNull(comparableList), ListUtilsKt.thirdOrNull(comparableList)}), operator);
                if (zCompareListOfTwo && zCompareListOfTwo2) {
                    return true;
                }
            }
        }
        return false;
    }
}
