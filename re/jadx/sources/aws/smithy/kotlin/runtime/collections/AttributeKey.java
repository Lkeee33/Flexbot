package aws.smithy.kotlin.runtime.collections;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AttributeKey<T> {
    public final String name;

    public AttributeKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        if (StringsKt__StringsKt.isBlank(name)) {
            throw new IllegalArgumentException("AttributeKey name must not be blank");
        }
    }

    public static AttributeKey copy$default(AttributeKey attributeKey, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = attributeKey.name;
        }
        attributeKey.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new AttributeKey(name);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AttributeKey) && Intrinsics.areEqual(this.name, ((AttributeKey) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("AttributeKey("));
    }
}
