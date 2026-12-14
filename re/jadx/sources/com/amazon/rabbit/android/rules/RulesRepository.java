package com.amazon.rabbit.android.rules;

import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.adaptiveguardrails.models.BusinessType;
import com.amazon.rabbit.android.adaptiveguardrails.models.Country;
import com.amazon.rabbit.android.adaptiveguardrails.models.Rule;
import com.amazon.rabbit.android.adaptiveguardrails.models.TransporterType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RulesRepository.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u000e\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/rules/RulesRepository;", "", "getRuleByName", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Rule;", "name", "", "country", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Country;", "businessType", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/BusinessType;", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "Lcom/amazon/rabbit/android/adaptiveguardrails/models/TransporterType;", "loadRules", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RulesRepository {
    Rule getRuleByName(String name, Country country, BusinessType businessType, TransporterType transporterType);

    Object loadRules(Continuation<? super Unit> continuation);
}
