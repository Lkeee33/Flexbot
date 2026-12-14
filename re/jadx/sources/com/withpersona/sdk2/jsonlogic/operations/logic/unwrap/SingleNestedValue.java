package com.withpersona.sdk2.jsonlogic.operations.logic.unwrap;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleNestedValue.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SingleNestedValue {
    public final Object value;

    public SingleNestedValue(Object obj) {
        this.value = obj;
    }

    public static SingleNestedValue copy$default(SingleNestedValue singleNestedValue, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = singleNestedValue.value;
        }
        singleNestedValue.getClass();
        return new SingleNestedValue(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SingleNestedValue) && Intrinsics.areEqual(this.value, ((SingleNestedValue) obj).value);
    }

    public final int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.value, "SingleNestedValue(value=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
