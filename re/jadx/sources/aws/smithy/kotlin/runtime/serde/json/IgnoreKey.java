package aws.smithy.kotlin.runtime.serde.json;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.serde.FieldTrait;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonFieldTraits.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class IgnoreKey implements FieldTrait {
    public final String key;

    public IgnoreKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }

    public static IgnoreKey copy$default(IgnoreKey ignoreKey, String key, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            key = ignoreKey.key;
        }
        ignoreKey.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return new IgnoreKey(key);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IgnoreKey) && Intrinsics.areEqual(this.key, ((IgnoreKey) obj).key);
    }

    public final int hashCode() {
        return this.key.hashCode();
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.key, new StringBuilder("IgnoreKey(key="));
    }
}
