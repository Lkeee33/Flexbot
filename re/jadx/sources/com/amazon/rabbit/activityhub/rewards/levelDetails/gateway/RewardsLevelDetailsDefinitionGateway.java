package com.amazon.rabbit.activityhub.rewards.levelDetails.gateway;

import com.amazon.rabbit.activityhub.rewards.model.BenefitProvidersMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: RewardsLevelDetailsDefinitionGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/RewardsLevelDetailsDefinitionGateway;", "", "getRewardsLevelDetailsDefinition", "Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/TierDetailsDefinition;", "tier", "", "benefitProvidersMessage", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvidersMessage;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RewardsLevelDetailsDefinitionGateway {
    TierDetailsDefinition getRewardsLevelDetailsDefinition(String tier, BenefitProvidersMessage benefitProvidersMessage);
}
