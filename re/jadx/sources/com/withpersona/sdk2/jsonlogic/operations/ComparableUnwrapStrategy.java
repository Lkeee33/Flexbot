package com.withpersona.sdk2.jsonlogic.operations;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* JADX INFO: compiled from: ComparableUnwrapStrategy.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ComparableUnwrapStrategy extends BooleanUnwrapStrategy {
    /* JADX WARN: Multi-variable type inference failed */
    default List<Comparable<?>> unwrapAsComparable(Comparable<?> comparable, Comparable<?> comparable2) {
        boolean z2 = comparable instanceof Number;
        if (z2 && (comparable2 instanceof Number)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(((Number) comparable).doubleValue()), Double.valueOf(((Number) comparable2).doubleValue())});
        }
        if ((comparable instanceof String) && (comparable2 instanceof Number)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) comparable), Double.valueOf(((Number) comparable2).doubleValue())});
        }
        if (z2 && (comparable2 instanceof String)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(((Number) comparable).doubleValue()), StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) comparable2)});
        }
        return ((comparable instanceof Boolean) || (comparable2 instanceof Boolean)) ? CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{unwrapValueAsBoolean(comparable), unwrapValueAsBoolean(comparable2)}) : unwrapAsComparableWithTypeSensitivity(comparable, comparable2);
    }

    default List<Comparable<?>> unwrapAsComparableWithTypeSensitivity(Comparable<?> comparable, Comparable<?> comparable2) {
        if (comparable != null && comparable2 != null && comparable.getClass() == comparable2.getClass()) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Comparable[]{comparable, comparable2});
        }
        if (comparable == null && comparable2 == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Comparable[]{comparable, comparable2});
        }
        return null;
    }
}
