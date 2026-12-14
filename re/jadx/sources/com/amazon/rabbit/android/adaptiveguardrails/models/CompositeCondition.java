package com.amazon.rabbit.android.adaptiveguardrails.models;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeCondition.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;", "", "operator", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/LogicalOperator;", "conditions", "", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner;", "action", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/LogicalOperator;Ljava/util/List;Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;)V", "getOperator", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/LogicalOperator;", "getConditions", "()Ljava/util/List;", "getAction", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CompositeCondition {
    private final Action action;
    private final List<CompositeConditionConditionsInner> conditions;
    private final LogicalOperator operator;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeCondition(LogicalOperator operator, List<? extends CompositeConditionConditionsInner> conditions, Action action) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        this.operator = operator;
        this.conditions = conditions;
        this.action = action;
    }

    public /* synthetic */ CompositeCondition(LogicalOperator logicalOperator, List list, Action action, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(logicalOperator, list, (i2 & 4) != 0 ? null : action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompositeCondition copy$default(CompositeCondition compositeCondition, LogicalOperator logicalOperator, List list, Action action, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            logicalOperator = compositeCondition.operator;
        }
        if ((i2 & 2) != 0) {
            list = compositeCondition.conditions;
        }
        if ((i2 & 4) != 0) {
            action = compositeCondition.action;
        }
        return compositeCondition.copy(logicalOperator, list, action);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LogicalOperator getOperator() {
        return this.operator;
    }

    public final List<CompositeConditionConditionsInner> component2() {
        return this.conditions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    public final CompositeCondition copy(LogicalOperator operator, List<? extends CompositeConditionConditionsInner> conditions, Action action) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        return new CompositeCondition(operator, conditions, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompositeCondition)) {
            return false;
        }
        CompositeCondition compositeCondition = (CompositeCondition) other;
        return this.operator == compositeCondition.operator && Intrinsics.areEqual(this.conditions, compositeCondition.conditions) && Intrinsics.areEqual(this.action, compositeCondition.action);
    }

    public final Action getAction() {
        return this.action;
    }

    public final List<CompositeConditionConditionsInner> getConditions() {
        return this.conditions;
    }

    public final LogicalOperator getOperator() {
        return this.operator;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(this.operator.hashCode() * 31, 31, this.conditions);
        Action action = this.action;
        return iM + (action == null ? 0 : action.hashCode());
    }

    public String toString() {
        return "CompositeCondition(operator=" + this.operator + ", conditions=" + this.conditions + ", action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
