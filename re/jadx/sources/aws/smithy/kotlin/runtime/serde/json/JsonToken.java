package aws.smithy.kotlin.runtime.serde.json;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonToken.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonToken;", "", "<init>", "()V", "BeginArray", "EndArray", "BeginObject", "EndObject", StandardDeliveryMetrics.NAME, "String", "Number", "Bool", "Null", "EndDocument", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$BeginArray;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$BeginObject;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$Bool;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$EndArray;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$EndDocument;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$EndObject;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$Name;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$Null;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$Number;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken$String;", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class JsonToken {

    /* JADX INFO: compiled from: JsonToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonToken$BeginArray;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken;", "<init>", "()V", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BeginArray extends JsonToken {
        public static final BeginArray INSTANCE = new BeginArray();

        private BeginArray() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonToken$BeginObject;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken;", "<init>", "()V", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BeginObject extends JsonToken {
        public static final BeginObject INSTANCE = new BeginObject();

        private BeginObject() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    public static final class Bool extends JsonToken {
        public final boolean value;

        public Bool(boolean z2) {
            super(0);
            this.value = z2;
        }

        public static Bool copy$default(Bool bool, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = bool.value;
            }
            bool.getClass();
            return new Bool(z2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Bool) && this.value == ((Bool) obj).value;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.value);
        }

        @Override // aws.smithy.kotlin.runtime.serde.json.JsonToken
        public final java.lang.String toString() {
            return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', new StringBuilder("Bool(value="), this.value);
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonToken$EndArray;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken;", "<init>", "()V", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EndArray extends JsonToken {
        public static final EndArray INSTANCE = new EndArray();

        private EndArray() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonToken$EndDocument;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken;", "<init>", "()V", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EndDocument extends JsonToken {
        public static final EndDocument INSTANCE = new EndDocument();

        private EndDocument() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonToken$EndObject;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken;", "<init>", "()V", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EndObject extends JsonToken {
        public static final EndObject INSTANCE = new EndObject();

        private EndObject() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    public static final class Name extends JsonToken {
        public final java.lang.String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Name(java.lang.String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static Name copy$default(Name name, java.lang.String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = name.value;
            }
            name.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new Name(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Name) && Intrinsics.areEqual(this.value, ((Name) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        @Override // aws.smithy.kotlin.runtime.serde.json.JsonToken
        public final java.lang.String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("Name(value="));
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonToken$Null;", "Laws/smithy/kotlin/runtime/serde/json/JsonToken;", "<init>", "()V", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Null extends JsonToken {
        public static final Null INSTANCE = new Null();

        private Null() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    public static final class Number extends JsonToken {
        public final java.lang.String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Number(java.lang.String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static Number copy$default(Number number, java.lang.String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = number.value;
            }
            number.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new Number(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Number) && Intrinsics.areEqual(this.value, ((Number) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        @Override // aws.smithy.kotlin.runtime.serde.json.JsonToken
        public final java.lang.String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("Number(value="));
        }
    }

    /* JADX INFO: compiled from: JsonToken.kt */
    public static final class String extends JsonToken {
        public final java.lang.String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public String(java.lang.String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static String copy$default(String string, java.lang.String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = string.value;
            }
            string.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new String(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof String) && Intrinsics.areEqual(this.value, ((String) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        @Override // aws.smithy.kotlin.runtime.serde.json.JsonToken
        public final java.lang.String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("String(value="));
        }
    }

    private JsonToken() {
    }

    public /* synthetic */ JsonToken(int i2) {
        this();
    }

    public java.lang.String toString() {
        if (Intrinsics.areEqual(this, BeginArray.INSTANCE)) {
            return "BeginArray";
        }
        if (Intrinsics.areEqual(this, EndArray.INSTANCE)) {
            return "EndArray";
        }
        if (Intrinsics.areEqual(this, BeginObject.INSTANCE)) {
            return "BeginObject";
        }
        if (Intrinsics.areEqual(this, EndObject.INSTANCE)) {
            return "EndObject";
        }
        if (this instanceof Name) {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', ((Name) this).value, new StringBuilder("Name("));
        }
        if (this instanceof String) {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', ((String) this).value, new StringBuilder("String("));
        }
        if (this instanceof Number) {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', ((Number) this).value, new StringBuilder("Number("));
        }
        if (this instanceof Bool) {
            return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', new StringBuilder("Bool("), ((Bool) this).value);
        }
        if (Intrinsics.areEqual(this, Null.INSTANCE)) {
            return "Null";
        }
        if (Intrinsics.areEqual(this, EndDocument.INSTANCE)) {
            return "EndDocument";
        }
        throw new NoWhenBranchMatchedException();
    }
}
