package com.amazon.rabbit.returns.business.filtering;

import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelfServiceEligibilityStrategyProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/filtering/SelfServiceEligibilityStrategyProvider;", "", "getEligibilityStrategy", "Lcom/amazon/rabbit/returns/business/filtering/SelfServiceEligibilityFilterStrategy;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SelfServiceEligibilityStrategyProvider {
    SelfServiceEligibilityFilterStrategy getEligibilityStrategy(ReturnsVersion returnsVersion);
}
