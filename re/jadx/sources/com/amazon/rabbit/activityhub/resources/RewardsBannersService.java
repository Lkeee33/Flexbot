package com.amazon.rabbit.activityhub.resources;

import com.amazon.rabbit.activityhub.rewards.model.RewardsBanners;
import kotlin.Metadata;

/* JADX INFO: compiled from: RewardsBannersService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/resources/RewardsBannersService;", "Lcom/amazon/rabbit/activityhub/resources/DataSetter;", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsBanners;", "getRewardsBanners", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RewardsBannersService extends DataSetter<RewardsBanners> {
    RewardsBanners getRewardsBanners();
}
