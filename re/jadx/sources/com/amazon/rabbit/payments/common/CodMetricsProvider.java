package com.amazon.rabbit.payments.common;

import androidx.annotation.Nullable;
import com.amazon.Codigo.currency;
import com.amazon.location.model.Location;
import com.amazon.rabbit.payments.common.metrics.CodPaymentMetricsConstants;
import com.amazon.rabbit.payments.common.model.PaymentMethod;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public interface CodMetricsProvider {
    void emitCodEventMetric(CodPaymentMetricsConstants.CODPaymentEventMetrics cODPaymentEventMetrics, @Nullable PaymentMethod paymentMethod, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z2);

    void postCashCollectedMetric(boolean z2, List<String> list, @Nullable PaymentMethod paymentMethod, @Nullable currency currencyVar, currency currencyVar2, @Nullable Location location, String str);

    void postInvalidCodDataMetric(@Nullable List<String> list, String str);
}
