package com.amazon.rabbit.activityhub.rewards;

import com.amazon.rabbit.activityhub.standings.model.ProviderStanding;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: RewardMultiplierUtils.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"DEFAULT_GOOD_MULTIPLIER", "", "DEFAULT_GREAT_MULTIPLIER", "DEFAULT_FANTASTIC_MULTIPLIER", "DEFAULT_MULTIPLIER_MAP", "", "Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RewardMultiplierUtilsKt {
    private static final double DEFAULT_FANTASTIC_MULTIPLIER = 3.0d;
    private static final double DEFAULT_GOOD_MULTIPLIER = 1.0d;
    private static final double DEFAULT_GREAT_MULTIPLIER = 2.0d;
    private static final Map<ProviderStanding.StandingBucket, Double> DEFAULT_MULTIPLIER_MAP = MapsKt__MapsKt.mapOf(TuplesKt.to(ProviderStanding.StandingBucket.GOOD, Double.valueOf(1.0d)), TuplesKt.to(ProviderStanding.StandingBucket.GREAT, Double.valueOf(2.0d)), TuplesKt.to(ProviderStanding.StandingBucket.FANTASTIC, Double.valueOf(3.0d)));
}
