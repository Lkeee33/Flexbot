package com.withpersona.sdk2.jsonlogic.utils;

import com.withpersona.sdk2.jsonlogic.type.JsonLogicList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* JADX INFO: compiled from: AnyUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AnyUtilsKt {
    private static final Comparable<?> getAsComparable(Object obj) {
        if (obj instanceof Comparable) {
            return (Comparable) obj;
        }
        if (obj instanceof List) {
            return new JsonLogicList((List) obj);
        }
        return null;
    }

    public static final List<Double> getAsDoubleList(Object obj) {
        return getDoubleList(getAsList(obj));
    }

    public static final List<Object> getAsList(Object obj) {
        List list = obj instanceof List ? (List) obj : null;
        return list != null ? new JsonLogicList(list) : new JsonLogicList(CollectionsKt__CollectionsJVMKt.listOf(obj));
    }

    public static final List<Comparable<?>> getComparableList(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Object> asList = getAsList(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asList, 10));
        Iterator<T> it = asList.iterator();
        while (it.hasNext()) {
            arrayList.add(getAsComparable(it.next()));
        }
        return arrayList;
    }

    private static final List<Double> getDoubleList(List<? extends Object> list) {
        List<? extends Object> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj : list2) {
            arrayList.add(obj instanceof Number ? Double.valueOf(((Number) obj).doubleValue()) : obj instanceof String ? StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj) : null);
        }
        return arrayList;
    }

    public static final boolean isExpression(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && !map.isEmpty()) {
            Set setKeySet = map.keySet();
            if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                return true;
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof String)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean isSingleNullList(Object obj) {
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        return list.size() == 1 && CollectionsKt___CollectionsKt.first(list) == null;
    }

    public static final String toStringOrEmpty(Object obj) {
        String string = obj != null ? obj.toString() : null;
        return string == null ? "" : string;
    }
}
