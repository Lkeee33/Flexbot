package com.amazon.rabbit.android.payments.data.cod;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider;
import com.amazon.rabbit.payments.common.IMoneyManager;
import java.math.BigDecimal;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoneyManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/data/cod/MoneyManager;", "Lcom/amazon/rabbit/payments/common/IMoneyManager;", "onRoadConfigurationProvider", "Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;)V", "getZero", "Lcom/amazon/rabbit/android/data/currency/Money;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MoneyManager implements IMoneyManager {
    private final OnRoadConfigurationProvider onRoadConfigurationProvider;

    @Inject
    public MoneyManager(OnRoadConfigurationProvider onRoadConfigurationProvider) {
        Intrinsics.checkNotNullParameter(onRoadConfigurationProvider, "onRoadConfigurationProvider");
        this.onRoadConfigurationProvider = onRoadConfigurationProvider;
    }

    @Override // com.amazon.rabbit.payments.common.IMoneyManager
    public Money getZero() {
        return new Money(BigDecimal.ZERO, this.onRoadConfigurationProvider.getOnRoadConfiguration().getDefaultCurrency());
    }
}
