package com.amazon.flex.scheduling.offers.remoteconfig;

import com.amazon.flex.scheduling.shared.models.behaviors.BlockPricingBehaviorType;
import kotlin.Metadata;

/* JADX INFO: compiled from: FskRemoteConfig.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u000fH&¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/remoteconfig/FskRemoteConfig;", "", "isFeatureEnabled", "", "fskFeature", "Lcom/amazon/flex/scheduling/offers/remoteconfig/FskFeatureToggle;", "resolveFeatureString", "", "Lcom/amazon/flex/scheduling/offers/remoteconfig/FskFeatureString;", "getBlockPricingBehavior", "Lcom/amazon/flex/scheduling/shared/models/behaviors/BlockPricingBehaviorType;", "fskRabbitBehavior", "Lcom/amazon/flex/scheduling/offers/remoteconfig/FskRabbitBehavior;", "getDouble", "", "Lcom/amazon/flex/scheduling/offers/remoteconfig/FskFeatureDouble;", "(Lcom/amazon/flex/scheduling/offers/remoteconfig/FskFeatureDouble;)Ljava/lang/Double;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FskRemoteConfig {
    BlockPricingBehaviorType getBlockPricingBehavior(FskRabbitBehavior fskRabbitBehavior);

    Double getDouble(FskFeatureDouble fskFeature);

    boolean isFeatureEnabled(FskFeatureToggle fskFeature);

    String resolveFeatureString(FskFeatureString fskFeature);
}
