package aws.smithy.kotlin.runtime.serde.formurl;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.serde.FieldTrait;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Traits.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class FormUrlSerialName implements FieldTrait {
    public final String name;

    public FormUrlSerialName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public static FormUrlSerialName copy$default(FormUrlSerialName formUrlSerialName, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = formUrlSerialName.name;
        }
        formUrlSerialName.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new FormUrlSerialName(name);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FormUrlSerialName) && Intrinsics.areEqual(this.name, ((FormUrlSerialName) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("FormUrlSerialName(name="));
    }
}
