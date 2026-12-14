package com.amazon.rabbit.activityhub.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.rewards.model.RewardsBanners;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleRewardsBannersService.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/activityhub/resources/SimpleRewardsBannersService;", "Lcom/amazon/rabbit/activityhub/resources/RewardsBannersService;", "<init>", "()V", "rewardsBanners", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsBanners;", "getRewardsBanners", "setData", "", "data", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimpleRewardsBannersService implements RewardsBannersService {
    public static final int $stable = 8;
    private RewardsBanners rewardsBanners;

    @Override // com.amazon.rabbit.activityhub.resources.RewardsBannersService
    public RewardsBanners getRewardsBanners() {
        return this.rewardsBanners;
    }

    @Override // com.amazon.rabbit.activityhub.resources.DataSetter
    public void setData(RewardsBanners data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.rewardsBanners = data;
    }
}
