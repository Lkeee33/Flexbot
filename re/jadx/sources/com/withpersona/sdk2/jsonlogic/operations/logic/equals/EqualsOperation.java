package com.withpersona.sdk2.jsonlogic.operations.logic.equals;

import com.withpersona.sdk2.jsonlogic.operations.ComparingOperation;
import com.withpersona.sdk2.jsonlogic.operations.logic.unwrap.EqualsUnwrapStrategy;
import com.withpersona.sdk2.jsonlogic.operations.logic.unwrap.SingleNestedValueUnwrapStrategy;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import com.withpersona.sdk2.jsonlogic.utils.ListUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EqualsOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface EqualsOperation extends ComparingOperation, EqualsUnwrapStrategy, SingleNestedValueUnwrapStrategy {
    default boolean compare(Object obj, Function2<? super Integer, ? super Integer, Boolean> operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        List<Object> asList = AnyUtilsKt.getAsList(obj);
        Object objUnwrapSingleNestedValueOrDefault = unwrapSingleNestedValueOrDefault(CollectionsKt___CollectionsKt.firstOrNull((List) asList));
        Object objUnwrapSingleNestedValueOrDefault2 = unwrapSingleNestedValueOrDefault(ListUtilsKt.secondOrNull(asList));
        EqualsTableOfTruth.INSTANCE.getClass();
        List list = EqualsTableOfTruth.get(objUnwrapSingleNestedValueOrDefault);
        List list2 = EqualsTableOfTruth.get(objUnwrapSingleNestedValueOrDefault2);
        if (list != null || list2 != null) {
            if (list != null ? list.contains(objUnwrapSingleNestedValueOrDefault2) : false) {
                return true;
            }
            return list2 != null ? list2.contains(objUnwrapSingleNestedValueOrDefault) : false;
        }
        List<Object> list3 = asList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(unwrapValue(it.next()));
        }
        return compareListOfTwo(arrayList, operator);
    }
}
