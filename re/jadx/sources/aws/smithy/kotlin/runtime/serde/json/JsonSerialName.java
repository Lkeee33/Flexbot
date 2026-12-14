package aws.smithy.kotlin.runtime.serde.json;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.serde.FieldTrait;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonFieldTraits.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class JsonSerialName implements FieldTrait {
    public final String name;

    public JsonSerialName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public static JsonSerialName copy$default(JsonSerialName jsonSerialName, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = jsonSerialName.name;
        }
        jsonSerialName.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new JsonSerialName(name);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JsonSerialName) && Intrinsics.areEqual(this.name, ((JsonSerialName) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("JsonSerialName(name="));
    }
}
