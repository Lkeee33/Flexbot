package com.withpersona.sdk2.inquiry.network.dto;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonLogicBoolean.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ParsedRules;", "", "<init>", "()V", "ComplexRules", "PrimitiveRule", "Lcom/withpersona/sdk2/inquiry/network/dto/ParsedRules$ComplexRules;", "Lcom/withpersona/sdk2/inquiry/network/dto/ParsedRules$PrimitiveRule;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ParsedRules {

    /* JADX INFO: compiled from: JsonLogicBoolean.kt */
    public static final class ComplexRules extends ParsedRules {
        public final Map<String, Object> expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ComplexRules(Map<String, ? extends Object> expression) {
            super(0);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static ComplexRules copy$default(ComplexRules complexRules, Map expression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                expression = complexRules.expression;
            }
            complexRules.getClass();
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new ComplexRules(expression);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ComplexRules) && Intrinsics.areEqual(this.expression, ((ComplexRules) obj).expression);
        }

        public final int hashCode() {
            return this.expression.hashCode();
        }

        public final String toString() {
            return DoubleList$$ExternalSyntheticOutline1.m("ComplexRules(expression=", CrashDetailKeys.CLOSED_PARENTHESIS, this.expression);
        }
    }

    /* JADX INFO: compiled from: JsonLogicBoolean.kt */
    public static final class PrimitiveRule extends ParsedRules {
        public final Object value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimitiveRule(Object value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static PrimitiveRule copy$default(PrimitiveRule primitiveRule, Object value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = primitiveRule.value;
            }
            primitiveRule.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new PrimitiveRule(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PrimitiveRule) && Intrinsics.areEqual(this.value, ((PrimitiveRule) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.value, "PrimitiveRule(value=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ParsedRules() {
    }

    public /* synthetic */ ParsedRules(int i2) {
        this();
    }
}
