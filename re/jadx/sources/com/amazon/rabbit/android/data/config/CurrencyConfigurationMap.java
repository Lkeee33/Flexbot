package com.amazon.rabbit.android.data.config;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableMap;
import java.math.RoundingMode;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrencyConfigurationMap.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/data/config/CurrencyConfigurationMap;", "", "<init>", "()V", "getCurrencyConfiguration", "Lcom/google/common/base/Optional;", "Lcom/amazon/rabbit/android/data/config/CurrencyConfiguration;", "currencyCode", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CurrencyConfigurationMap {
    public static final int $stable = 0;
    private static final Map<String, CurrencyConfiguration> CURRENCY_CONFIGURATION_MAP;
    private static final CurrencyConfiguration IN_CURRENCY_CONFIGURATION;

    static {
        CurrencyConfiguration currencyConfigurationBuild = new CurrencyConfiguration.Builder().withCashOnHandMaxFractionalDigits(2).withCashOnHandRoundingMode(RoundingMode.HALF_UP).build();
        IN_CURRENCY_CONFIGURATION = currencyConfigurationBuild;
        ImmutableMap immutableMapOf = ImmutableMap.of("INR", currencyConfigurationBuild);
        Intrinsics.checkNotNullExpressionValue(immutableMapOf, "of(...)");
        CURRENCY_CONFIGURATION_MAP = immutableMapOf;
    }

    @Inject
    public CurrencyConfigurationMap() {
    }

    public final Optional<CurrencyConfiguration> getCurrencyConfiguration(String currencyCode) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Optional<CurrencyConfiguration> optionalFromNullable = Optional.fromNullable(CURRENCY_CONFIGURATION_MAP.get(currencyCode));
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        return optionalFromNullable;
    }
}
