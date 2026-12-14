package com.withpersona.sdk2.jsonlogic.operations.logic.unwrap;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: TruthyUnwrapStrategy.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface TruthyUnwrapStrategy {
    default boolean unwrapValueAsBoolean(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue() != 0.0d;
        }
        if (obj instanceof String) {
            return (((CharSequence) obj).length() <= 0 || Intrinsics.areEqual(obj, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI) || Intrinsics.areEqual(obj, "null")) ? false : true;
        }
        if (obj instanceof Collection) {
            return !((Collection) obj).isEmpty();
        }
        return ((obj instanceof Object[]) && ((Object[]) obj).length == 0) ? false : true;
    }
}
