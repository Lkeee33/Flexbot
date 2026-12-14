package com.amazon.rabbit.asl.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.JsonPath;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChoiceRules.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/asl/model/NumericGreaterThanEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/ChoiceRule;", "value", "Ljava/math/BigDecimal;", "variable", "Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "<init>", "(Ljava/math/BigDecimal;Lcom/amazon/rabbit/asl/interpreter/JsonPath;)V", "getValue", "()Ljava/math/BigDecimal;", "getVariable", "()Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "evaluate", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NumericGreaterThanEqualsChoiceRule extends ChoiceRule {

    @SerializedName("NumericGreaterThanEquals")
    private final BigDecimal value;

    @SerializedName("Variable")
    private final JsonPath variable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumericGreaterThanEqualsChoiceRule(BigDecimal value, JsonPath variable) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(variable, "variable");
        this.value = value;
        this.variable = variable;
    }

    public static /* synthetic */ NumericGreaterThanEqualsChoiceRule copy$default(NumericGreaterThanEqualsChoiceRule numericGreaterThanEqualsChoiceRule, BigDecimal bigDecimal, JsonPath jsonPath, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bigDecimal = numericGreaterThanEqualsChoiceRule.value;
        }
        if ((i2 & 2) != 0) {
            jsonPath = numericGreaterThanEqualsChoiceRule.variable;
        }
        return numericGreaterThanEqualsChoiceRule.copy(bigDecimal, jsonPath);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BigDecimal getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonPath getVariable() {
        return this.variable;
    }

    public final NumericGreaterThanEqualsChoiceRule copy(BigDecimal value, JsonPath variable) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(variable, "variable");
        return new NumericGreaterThanEqualsChoiceRule(value, variable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NumericGreaterThanEqualsChoiceRule)) {
            return false;
        }
        NumericGreaterThanEqualsChoiceRule numericGreaterThanEqualsChoiceRule = (NumericGreaterThanEqualsChoiceRule) other;
        return Intrinsics.areEqual(this.value, numericGreaterThanEqualsChoiceRule.value) && Intrinsics.areEqual(this.variable, numericGreaterThanEqualsChoiceRule.variable);
    }

    @Override // com.amazon.rabbit.asl.model.ChoiceRule
    public boolean evaluate(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        BigDecimal asBigDecimal = this.variable.getAsBigDecimal(input);
        return asBigDecimal != null && asBigDecimal.compareTo(this.value) >= 0;
    }

    public final BigDecimal getValue() {
        return this.value;
    }

    public final JsonPath getVariable() {
        return this.variable;
    }

    public int hashCode() {
        return this.variable.hashCode() + (this.value.hashCode() * 31);
    }

    public String toString() {
        return "NumericGreaterThanEqualsChoiceRule(value=" + this.value + ", variable=" + this.variable + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
