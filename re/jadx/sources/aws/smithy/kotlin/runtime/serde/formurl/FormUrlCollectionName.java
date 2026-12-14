package aws.smithy.kotlin.runtime.serde.formurl;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.serde.FieldTrait;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Traits.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class FormUrlCollectionName implements FieldTrait {
    public static final Companion Companion = new Companion(0);
    private static final FormUrlCollectionName Default = new FormUrlCollectionName("member");
    public final String member;

    /* JADX INFO: compiled from: Traits.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/formurl/FormUrlCollectionName$Companion;", "", "<init>", "()V", "serde-form-url"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public FormUrlCollectionName(String member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.member = member;
    }

    public static FormUrlCollectionName copy$default(FormUrlCollectionName formUrlCollectionName, String member, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            member = formUrlCollectionName.member;
        }
        formUrlCollectionName.getClass();
        Intrinsics.checkNotNullParameter(member, "member");
        return new FormUrlCollectionName(member);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FormUrlCollectionName) && Intrinsics.areEqual(this.member, ((FormUrlCollectionName) obj).member);
    }

    public final int hashCode() {
        return this.member.hashCode();
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.member, new StringBuilder("FormUrlCollectionName(member="));
    }
}
