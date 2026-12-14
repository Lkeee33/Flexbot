package com.amazon.rabbit.android.ruleprocessor;

import com.amazon.rabbit.android.adaptiveguardrails.models.Rule;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RuleProcessor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/ruleprocessor/RuleProcessor;", "", "evaluateRule", "Lcom/amazon/rabbit/android/ruleprocessor/RuleEvaluationResult;", "rule", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Rule;", "configurations", "Lcom/google/gson/JsonObject;", "context", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/Rule;Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RuleProcessor {
    Object evaluateRule(Rule rule, JsonObject jsonObject, JsonObject jsonObject2, Continuation<? super RuleEvaluationResult> continuation);
}
