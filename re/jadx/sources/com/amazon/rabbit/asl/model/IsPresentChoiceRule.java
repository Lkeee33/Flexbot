package com.amazon.rabbit.asl.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.JsonPath;
import com.amazon.rabbit.asl.interpreter.PathNotFoundException;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChoiceRules.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/asl/model/IsPresentChoiceRule;", "Lcom/amazon/rabbit/asl/model/ChoiceRule;", "value", "", "variable", "Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "<init>", "(ZLcom/amazon/rabbit/asl/interpreter/JsonPath;)V", "getValue", "()Z", "getVariable", "()Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "evaluate", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IsPresentChoiceRule extends ChoiceRule {

    @SerializedName("IsPresent")
    private final boolean value;

    @SerializedName("Variable")
    private final JsonPath variable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IsPresentChoiceRule(boolean z2, JsonPath variable) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(variable, "variable");
        this.value = z2;
        this.variable = variable;
    }

    public static /* synthetic */ IsPresentChoiceRule copy$default(IsPresentChoiceRule isPresentChoiceRule, boolean z2, JsonPath jsonPath, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = isPresentChoiceRule.value;
        }
        if ((i2 & 2) != 0) {
            jsonPath = isPresentChoiceRule.variable;
        }
        return isPresentChoiceRule.copy(z2, jsonPath);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonPath getVariable() {
        return this.variable;
    }

    public final IsPresentChoiceRule copy(boolean value, JsonPath variable) {
        Intrinsics.checkNotNullParameter(variable, "variable");
        return new IsPresentChoiceRule(value, variable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IsPresentChoiceRule)) {
            return false;
        }
        IsPresentChoiceRule isPresentChoiceRule = (IsPresentChoiceRule) other;
        return this.value == isPresentChoiceRule.value && Intrinsics.areEqual(this.variable, isPresentChoiceRule.variable);
    }

    @Override // com.amazon.rabbit.asl.model.ChoiceRule
    public boolean evaluate(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            this.variable.get(input, Boolean.FALSE);
            return this.value;
        } catch (PathNotFoundException unused) {
            return !this.value;
        }
    }

    public final boolean getValue() {
        return this.value;
    }

    public final JsonPath getVariable() {
        return this.variable;
    }

    public int hashCode() {
        return this.variable.hashCode() + (Boolean.hashCode(this.value) * 31);
    }

    public String toString() {
        return "IsPresentChoiceRule(value=" + this.value + ", variable=" + this.variable + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
