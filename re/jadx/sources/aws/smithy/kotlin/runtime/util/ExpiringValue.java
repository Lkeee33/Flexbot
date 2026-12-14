package aws.smithy.kotlin.runtime.util;

import aws.smithy.kotlin.runtime.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CachedValue.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ExpiringValue<T> {
    public final Instant expiresAt;
    public final T value;

    public ExpiringValue(T t2, Instant expiresAt) {
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        this.value = t2;
        this.expiresAt = expiresAt;
    }

    public static ExpiringValue copy$default(ExpiringValue expiringValue, Object obj, Instant expiresAt, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = expiringValue.value;
        }
        if ((i2 & 2) != 0) {
            expiresAt = expiringValue.expiresAt;
        }
        expiringValue.getClass();
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        return new ExpiringValue(obj, expiresAt);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExpiringValue)) {
            return false;
        }
        ExpiringValue expiringValue = (ExpiringValue) obj;
        return Intrinsics.areEqual(this.value, expiringValue.value) && Intrinsics.areEqual(this.expiresAt, expiringValue.expiresAt);
    }

    public final int hashCode() {
        T t2 = this.value;
        return this.expiresAt.value.hashCode() + ((t2 == null ? 0 : t2.hashCode()) * 31);
    }

    public final String toString() {
        return "ExpiringValue(value=" + this.value + ", expiresAt=" + this.expiresAt + ')';
    }
}
