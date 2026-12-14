package com.amazon.rabbit.remoteconfig.evaluator.model;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Condition.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/model/Condition;", "", "attribute", "", "operator", "Lcom/amazon/rabbit/remoteconfig/evaluator/model/Operator;", "values", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/remoteconfig/evaluator/model/Operator;Ljava/util/List;)V", "getAttribute", "()Ljava/lang/String;", "getOperator", "()Lcom/amazon/rabbit/remoteconfig/evaluator/model/Operator;", "getValues", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Condition {
    private final String attribute;
    private final Operator operator;
    private final List<String> values;

    public Condition(String attribute, Operator operator, List<String> values) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(values, "values");
        this.attribute = attribute;
        this.operator = operator;
        this.values = values;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Condition copy$default(Condition condition, String str, Operator operator, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = condition.attribute;
        }
        if ((i2 & 2) != 0) {
            operator = condition.operator;
        }
        if ((i2 & 4) != 0) {
            list = condition.values;
        }
        return condition.copy(str, operator, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Operator getOperator() {
        return this.operator;
    }

    public final List<String> component3() {
        return this.values;
    }

    public final Condition copy(String attribute, Operator operator, List<String> values) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(values, "values");
        return new Condition(attribute, operator, values);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Condition)) {
            return false;
        }
        Condition condition = (Condition) other;
        return Intrinsics.areEqual(this.attribute, condition.attribute) && this.operator == condition.operator && Intrinsics.areEqual(this.values, condition.values);
    }

    public final String getAttribute() {
        return this.attribute;
    }

    public final Operator getOperator() {
        return this.operator;
    }

    public final List<String> getValues() {
        return this.values;
    }

    public int hashCode() {
        return this.values.hashCode() + ((this.operator.hashCode() + (this.attribute.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.attribute;
        Operator operator = this.operator;
        List<String> list = this.values;
        StringBuilder sb = new StringBuilder("Condition(attribute=");
        sb.append(str);
        sb.append(", operator=");
        sb.append(operator);
        sb.append(", values=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
