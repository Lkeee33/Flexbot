package com.amazon.rabbit.android.payments.data.cod;

import com.google.common.base.Optional;
import com.google.common.collect.ImmutableMap;
import java.math.RoundingMode;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes9.dex */
@Singleton
public class CurrencyConfigurationMap {
    private static final Map<String, CurrencyConfiguration> CURRENCY_CONFIGURATION_MAP;
    private static final CurrencyConfiguration IN_CURRENCY_CONFIGURATION;

    static {
        CurrencyConfiguration currencyConfigurationBuild = new CurrencyConfiguration.Builder().withCashOnHandMaxFractionalDigits(2).withCashOnHandRoundingMode(RoundingMode.HALF_UP).build();
        IN_CURRENCY_CONFIGURATION = currencyConfigurationBuild;
        CURRENCY_CONFIGURATION_MAP = ImmutableMap.of("INR", currencyConfigurationBuild);
    }

    @Inject
    public CurrencyConfigurationMap() {
    }

    public Optional<CurrencyConfiguration> getCurrencyConfiguration(String str) {
        return Optional.fromNullable(CURRENCY_CONFIGURATION_MAP.get(str));
    }
}
