package com.amazon.rabbit.android.adaptiveguardrails.models;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Rule.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003JN\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/Rule;", "", "name", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleName;", "version", "", "conditions", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;", "ruleMetadata", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleMetadata;", ExtendedNewsfeedRow.PRIORITY, "", "action", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleName;Ljava/lang/String;Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleMetadata;Ljava/lang/Integer;Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;)V", "getName", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleName;", "getVersion", "()Ljava/lang/String;", "getConditions", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;", "getRuleMetadata", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleMetadata;", "getPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAction", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleName;Ljava/lang/String;Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleMetadata;Ljava/lang/Integer;Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;)Lcom/amazon/rabbit/android/adaptiveguardrails/models/Rule;", "equals", "", "other", "hashCode", "toString", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Rule {
    private final Action action;
    private final CompositeCondition conditions;
    private final RuleName name;
    private final Integer priority;
    private final RuleMetadata ruleMetadata;
    private final String version;

    public Rule(RuleName name, String version, CompositeCondition conditions, RuleMetadata ruleMetadata, Integer num, Action action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(ruleMetadata, "ruleMetadata");
        this.name = name;
        this.version = version;
        this.conditions = conditions;
        this.ruleMetadata = ruleMetadata;
        this.priority = num;
        this.action = action;
    }

    public /* synthetic */ Rule(RuleName ruleName, String str, CompositeCondition compositeCondition, RuleMetadata ruleMetadata, Integer num, Action action, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(ruleName, str, compositeCondition, ruleMetadata, (i2 & 16) != 0 ? 0 : num, (i2 & 32) != 0 ? null : action);
    }

    public static /* synthetic */ Rule copy$default(Rule rule, RuleName ruleName, String str, CompositeCondition compositeCondition, RuleMetadata ruleMetadata, Integer num, Action action, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ruleName = rule.name;
        }
        if ((i2 & 2) != 0) {
            str = rule.version;
        }
        if ((i2 & 4) != 0) {
            compositeCondition = rule.conditions;
        }
        if ((i2 & 8) != 0) {
            ruleMetadata = rule.ruleMetadata;
        }
        if ((i2 & 16) != 0) {
            num = rule.priority;
        }
        if ((i2 & 32) != 0) {
            action = rule.action;
        }
        Integer num2 = num;
        Action action2 = action;
        return rule.copy(ruleName, str, compositeCondition, ruleMetadata, num2, action2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RuleName getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CompositeCondition getConditions() {
        return this.conditions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RuleMetadata getRuleMetadata() {
        return this.ruleMetadata;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    public final Rule copy(RuleName name, String version, CompositeCondition conditions, RuleMetadata ruleMetadata, Integer priority, Action action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(ruleMetadata, "ruleMetadata");
        return new Rule(name, version, conditions, ruleMetadata, priority, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rule)) {
            return false;
        }
        Rule rule = (Rule) other;
        return this.name == rule.name && Intrinsics.areEqual(this.version, rule.version) && Intrinsics.areEqual(this.conditions, rule.conditions) && Intrinsics.areEqual(this.ruleMetadata, rule.ruleMetadata) && Intrinsics.areEqual(this.priority, rule.priority) && Intrinsics.areEqual(this.action, rule.action);
    }

    public final Action getAction() {
        return this.action;
    }

    public final CompositeCondition getConditions() {
        return this.conditions;
    }

    public final RuleName getName() {
        return this.name;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final RuleMetadata getRuleMetadata() {
        return this.ruleMetadata;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = (this.ruleMetadata.hashCode() + ((this.conditions.hashCode() + c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.version)) * 31)) * 31;
        Integer num = this.priority;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Action action = this.action;
        return iHashCode2 + (action != null ? action.hashCode() : 0);
    }

    public String toString() {
        return "Rule(name=" + this.name + ", version=" + this.version + ", conditions=" + this.conditions + ", ruleMetadata=" + this.ruleMetadata + ", priority=" + this.priority + ", action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
