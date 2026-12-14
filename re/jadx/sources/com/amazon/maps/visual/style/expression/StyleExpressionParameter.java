package com.amazon.maps.visual.style.expression;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StyleExpressionParameter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Value", "Expression", "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter$Expression;", "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter$Value;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StyleExpressionParameter<T> {

    /* JADX INFO: compiled from: StyleExpressionParameter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter$Expression;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", "expression", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Expression<T> extends StyleExpressionParameter<T> {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Expression(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ Expression copy$default(Expression expression, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expression.expression;
            }
            return expression.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final Expression<T> copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new Expression<>(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Expression) && Intrinsics.areEqual(this.expression, ((Expression) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "Expression(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpressionParameter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter$Value;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", "value", "<init>", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter$Value;", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Value<T> extends StyleExpressionParameter<T> {
        private final T value;

        public Value(T t2) {
            super(null);
            this.value = t2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Value copy$default(Value value, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = value.value;
            }
            return value.copy(obj);
        }

        public final T component1() {
            return this.value;
        }

        public final Value<T> copy(T value) {
            return new Value<>(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Value) && Intrinsics.areEqual(this.value, ((Value) other).value);
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            T t2 = this.value;
            if (t2 == null) {
                return 0;
            }
            return t2.hashCode();
        }

        public String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.value, "Value(value=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private StyleExpressionParameter() {
    }

    public /* synthetic */ StyleExpressionParameter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
