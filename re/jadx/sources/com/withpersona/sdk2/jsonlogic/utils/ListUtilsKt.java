package com.withpersona.sdk2.jsonlogic.utils;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ListUtilsKt {
    public static final Map<String, Object> getMappingOperationOrNull(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Object objSecondOrNull = secondOrNull(list);
        if (!AnyUtilsKt.isExpression(objSecondOrNull)) {
            objSecondOrNull = null;
        }
        if (objSecondOrNull instanceof Map) {
            return (Map) objSecondOrNull;
        }
        return null;
    }

    public static final <T> T secondOrNull(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return (T) CollectionsKt___CollectionsKt.getOrNull(list, 1);
    }

    public static final <T> T thirdOrNull(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return (T) CollectionsKt___CollectionsKt.getOrNull(list, 2);
    }
}
