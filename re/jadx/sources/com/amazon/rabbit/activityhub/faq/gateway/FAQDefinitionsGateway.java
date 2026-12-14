package com.amazon.rabbit.activityhub.faq.gateway;

import com.amazon.rabbit.activityhub.statemachine.ActivityHubStateMachineSynchronizer;
import kotlin.Metadata;

/* JADX INFO: compiled from: FAQDefinitionsGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/faq/gateway/FAQDefinitionsGateway;", "", "getStandingsFAQDefinitions", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQDefinition;", ActivityHubStateMachineSynchronizer.IS_COMPLIMENTS_ENABLED, "", "getRewardsFAQDefinitions", "getAchievementsFAQDefinitions", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FAQDefinitionsGateway {
    FAQDefinition getAchievementsFAQDefinitions(boolean isComplimentsEnabled);

    FAQDefinition getRewardsFAQDefinitions();

    FAQDefinition getStandingsFAQDefinitions(boolean isComplimentsEnabled);
}
