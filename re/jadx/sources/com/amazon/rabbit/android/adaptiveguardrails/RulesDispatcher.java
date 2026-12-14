package com.amazon.rabbit.android.adaptiveguardrails;

import com.amazon.rabbit.android.adaptiveguardrails.context.GuardrailContext;
import com.amazon.rabbit.android.ruleprocessor.RuleEvaluationResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: RulesDispatcher.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH&J>\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/RulesDispatcher;", "", "initialize", "", "evaluateRule", "Lcom/amazon/rabbit/android/ruleprocessor/RuleEvaluationResult;", "context", "Lcom/amazon/rabbit/android/adaptiveguardrails/context/GuardrailContext;", "(Lcom/amazon/rabbit/android/adaptiveguardrails/context/GuardrailContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateRuleBlocking", "timeout", "", "evaluateRulesAsync", "", "Lkotlinx/coroutines/Deferred;", "contexts", "scope", "Lkotlinx/coroutines/CoroutineScope;", "recordMetrics", "", "evaluateCachedRule", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RulesDispatcher {

    /* JADX INFO: compiled from: RulesDispatcher.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ RuleEvaluationResult evaluateRuleBlocking$default(RulesDispatcher rulesDispatcher, GuardrailContext guardrailContext, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateRuleBlocking");
        }
        if ((i2 & 2) != 0) {
            j2 = 100;
        }
        return rulesDispatcher.evaluateRuleBlocking(guardrailContext, j2);
    }

    static /* synthetic */ List evaluateRulesAsync$default(RulesDispatcher rulesDispatcher, List list, CoroutineScope coroutineScope, long j2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateRulesAsync");
        }
        if ((i2 & 4) != 0) {
            j2 = 100;
        }
        long j3 = j2;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return rulesDispatcher.evaluateRulesAsync(list, coroutineScope, j3, z2);
    }

    RuleEvaluationResult evaluateCachedRule(GuardrailContext context);

    Object evaluateRule(GuardrailContext guardrailContext, Continuation<? super RuleEvaluationResult> continuation);

    RuleEvaluationResult evaluateRuleBlocking(GuardrailContext context, long timeout);

    List<Deferred<RuleEvaluationResult>> evaluateRulesAsync(List<? extends GuardrailContext> contexts, CoroutineScope scope, long timeout, boolean recordMetrics);

    void initialize();
}
