package com.amazon.rabbit.android.rules;

import com.amazon.rabbit.android.adaptiveguardrails.models.Rule;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RulesDataSource.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/rules/RulesDataSource;", "", "loadRules", "", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Rule;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RulesDataSource {
    Object loadRules(Continuation<? super List<Rule>> continuation);
}
