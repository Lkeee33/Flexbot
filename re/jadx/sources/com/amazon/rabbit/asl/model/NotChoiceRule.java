package com.amazon.rabbit.asl.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChoiceRules.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\t\u0010\u000b\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/asl/model/NotChoiceRule;", "Lcom/amazon/rabbit/asl/model/ChoiceRule;", "rule", "<init>", "(Lcom/amazon/rabbit/asl/model/ChoiceRule;)V", "getRule", "()Lcom/amazon/rabbit/asl/model/ChoiceRule;", "evaluate", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NotChoiceRule extends ChoiceRule {

    @SerializedName("Not")
    private final ChoiceRule rule;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotChoiceRule(ChoiceRule rule) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.rule = rule;
    }

    public static /* synthetic */ NotChoiceRule copy$default(NotChoiceRule notChoiceRule, ChoiceRule choiceRule, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            choiceRule = notChoiceRule.rule;
        }
        return notChoiceRule.copy(choiceRule);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChoiceRule getRule() {
        return this.rule;
    }

    public final NotChoiceRule copy(ChoiceRule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        return new NotChoiceRule(rule);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NotChoiceRule) && Intrinsics.areEqual(this.rule, ((NotChoiceRule) other).rule);
    }

    @Override // com.amazon.rabbit.asl.model.ChoiceRule
    public boolean evaluate(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return !this.rule.evaluate(input);
    }

    public final ChoiceRule getRule() {
        return this.rule;
    }

    public int hashCode() {
        return this.rule.hashCode();
    }

    public String toString() {
        return "NotChoiceRule(rule=" + this.rule + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
