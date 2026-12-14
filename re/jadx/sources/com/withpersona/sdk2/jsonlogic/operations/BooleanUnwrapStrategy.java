package com.withpersona.sdk2.jsonlogic.operations;

import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* JADX INFO: compiled from: BooleanUnwrapStrategy.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface BooleanUnwrapStrategy {
    default Boolean unwrapValueAsBoolean(Object obj) {
        Double doubleOrNull;
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).longValue() > 0);
        }
        if (!(obj instanceof String) || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj)) == null) {
            return null;
        }
        return Boolean.valueOf(((long) doubleOrNull.doubleValue()) > 0);
    }
}
