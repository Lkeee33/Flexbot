package aws.smithy.kotlin.runtime.serde.formurl;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.serde.FieldTrait;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Traits.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class QueryLiteral implements FieldTrait {
    public final String key;
    public final String value;

    public QueryLiteral(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.key = key;
        this.value = value;
    }

    public static QueryLiteral copy$default(QueryLiteral queryLiteral, String key, String value, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            key = queryLiteral.key;
        }
        if ((i2 & 2) != 0) {
            value = queryLiteral.value;
        }
        queryLiteral.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return new QueryLiteral(key, value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryLiteral)) {
            return false;
        }
        QueryLiteral queryLiteral = (QueryLiteral) obj;
        return Intrinsics.areEqual(this.key, queryLiteral.key) && Intrinsics.areEqual(this.value, queryLiteral.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryLiteral(key=");
        sb.append(this.key);
        sb.append(", value=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, sb);
    }
}
