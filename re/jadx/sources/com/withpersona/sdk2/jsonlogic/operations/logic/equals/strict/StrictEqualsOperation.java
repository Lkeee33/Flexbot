package com.withpersona.sdk2.jsonlogic.operations.logic.equals.strict;

import com.withpersona.sdk2.jsonlogic.operations.logic.equals.EqualsOperation;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StrictEqualsOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface StrictEqualsOperation extends EqualsOperation {
    @Override // com.withpersona.sdk2.jsonlogic.operations.logic.equals.EqualsOperation
    default boolean compare(Object obj, Function2<? super Integer, ? super Integer, Boolean> operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        List<Object> asList = AnyUtilsKt.getAsList(obj);
        if (asList.size() == 1) {
            return false;
        }
        List<Object> list = asList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(unwrapValue(it.next()));
        }
        return compareListOfTwo(arrayList, operator);
    }

    @Override // com.withpersona.sdk2.jsonlogic.operations.logic.unwrap.EqualsUnwrapStrategy
    default Object unwrapValue(Object obj) {
        Number number = obj instanceof Number ? (Number) obj : null;
        return number != null ? Double.valueOf(number.doubleValue()) : obj;
    }
}
