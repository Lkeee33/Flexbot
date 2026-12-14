package com.withpersona.sdk2.jsonlogic.string;

import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: StringUnwrapStrategy.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface StringUnwrapStrategy {
    default String unwrapValueAsString(Object obj) {
        List<Object> asList = AnyUtilsKt.getAsList(obj);
        if (asList.size() <= 1) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) asList);
            if (objFirstOrNull instanceof String) {
                return (String) objFirstOrNull;
            }
        }
        return null;
    }
}
