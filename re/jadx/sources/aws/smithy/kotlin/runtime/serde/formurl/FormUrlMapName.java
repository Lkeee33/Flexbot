package aws.smithy.kotlin.runtime.serde.formurl;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.serde.FieldTrait;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Traits.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Laws/smithy/kotlin/runtime/serde/formurl/FormUrlMapName;", "Laws/smithy/kotlin/runtime/serde/FieldTrait;", "Companion", "serde-form-url"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FormUrlMapName implements FieldTrait {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final FormUrlMapName Default = new FormUrlMapName("key", "value");
    public final String key;
    public final String value;

    /* JADX INFO: compiled from: Traits.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/formurl/FormUrlMapName$Companion;", "", "<init>", "()V", "serde-form-url"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FormUrlMapName() {
        FormUrlMapName formUrlMapName = Default;
        this(formUrlMapName.key, formUrlMapName.value);
    }

    public FormUrlMapName(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.key = key;
        this.value = value;
    }

    public static FormUrlMapName copy$default(FormUrlMapName formUrlMapName, String key, String value, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            key = formUrlMapName.key;
        }
        if ((i2 & 2) != 0) {
            value = formUrlMapName.value;
        }
        formUrlMapName.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return new FormUrlMapName(key, value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FormUrlMapName)) {
            return false;
        }
        FormUrlMapName formUrlMapName = (FormUrlMapName) obj;
        return Intrinsics.areEqual(this.key, formUrlMapName.key) && Intrinsics.areEqual(this.value, formUrlMapName.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FormUrlMapName(key=");
        sb.append(this.key);
        sb.append(", value=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, sb);
    }
}
