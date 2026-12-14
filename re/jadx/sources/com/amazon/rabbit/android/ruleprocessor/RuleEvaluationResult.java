package com.amazon.rabbit.android.ruleprocessor;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.adaptiveguardrails.models.Action;
import com.amazon.rabbit.android.adaptiveguardrails.models.FieldCondition;
import com.amazon.rabbit.android.adaptiveguardrails.models.Operand;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RuleProcessor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0003J/\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u000eHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/ruleprocessor/RuleEvaluationResult;", "", "action", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "failedCondition", "Lkotlin/Pair;", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/FieldCondition;", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;Lkotlin/Pair;)V", "getAction", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "getFailedCondition", "()Lkotlin/Pair;", MetricsConstants.DESCRIPTION, "", "getDescription", "()Ljava/lang/String;", "applicable", "", "getApplicable", "()Z", "isError", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RuleEvaluationResult {
    private final Action action;
    private final Pair<FieldCondition, Object> failedCondition;

    public RuleEvaluationResult(Action action, Pair<FieldCondition, ? extends Object> pair) {
        this.action = action;
        this.failedCondition = pair;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RuleEvaluationResult copy$default(RuleEvaluationResult ruleEvaluationResult, Action action, Pair pair, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            action = ruleEvaluationResult.action;
        }
        if ((i2 & 2) != 0) {
            pair = ruleEvaluationResult.failedCondition;
        }
        return ruleEvaluationResult.copy(action, pair);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    public final Pair<FieldCondition, Object> component2() {
        return this.failedCondition;
    }

    public final RuleEvaluationResult copy(Action action, Pair<FieldCondition, ? extends Object> failedCondition) {
        return new RuleEvaluationResult(action, failedCondition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuleEvaluationResult)) {
            return false;
        }
        RuleEvaluationResult ruleEvaluationResult = (RuleEvaluationResult) other;
        return Intrinsics.areEqual(this.action, ruleEvaluationResult.action) && Intrinsics.areEqual(this.failedCondition, ruleEvaluationResult.failedCondition);
    }

    public final Action getAction() {
        return this.action;
    }

    public final boolean getApplicable() {
        return this.action != null;
    }

    public final String getDescription() {
        Pair<FieldCondition, Object> pair = this.failedCondition;
        if (pair == null) {
            return null;
        }
        FieldCondition fieldCondition = pair.first;
        Object obj = pair.second;
        String valuePath = fieldCondition.getValuePath();
        Operand operand = fieldCondition.getOperand();
        String thresholdPath = fieldCondition.getThresholdPath();
        StringBuilder sb = new StringBuilder();
        sb.append(valuePath);
        sb.append(" ");
        sb.append(operand);
        sb.append(" ");
        sb.append(obj);
        return MetricSchema$$ExternalSyntheticOutline1.m(sb, " (expected: ", thresholdPath, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final Pair<FieldCondition, Object> getFailedCondition() {
        return this.failedCondition;
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        Pair<FieldCondition, Object> pair = this.failedCondition;
        return iHashCode + (pair != null ? pair.hashCode() : 0);
    }

    public final boolean isError() {
        return this.action == null && this.failedCondition == null;
    }

    public String toString() {
        return "RuleEvaluationResult(action=" + this.action + ", failedCondition=" + this.failedCondition + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
