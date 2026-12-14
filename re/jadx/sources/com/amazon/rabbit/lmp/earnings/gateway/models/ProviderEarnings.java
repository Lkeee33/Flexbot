package com.amazon.rabbit.lmp.earnings.gateway.models;

import com.amazon.rabbit.android.data.currency.Money;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017\u0082\u0001\u0003\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/ProviderEarnings;", "", "<init>", "()V", "identifier", "", "getIdentifier", "()Ljava/lang/String;", "type", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsType;", "getType", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsType;", "paymentStatus", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsStatus;", "getPaymentStatus", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsStatus;", "amount", "Lcom/amazon/rabbit/android/data/currency/Money;", "getAmount", "()Lcom/amazon/rabbit/android/data/currency/Money;", "earningCreationEpochSeconds", "Lorg/joda/time/DateTime;", "getEarningCreationEpochSeconds", "()Lorg/joda/time/DateTime;", "plannedSettlementEpochSeconds", "getPlannedSettlementEpochSeconds", "actualSettlementEpochSeconds", "getActualSettlementEpochSeconds", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/AdjustmentEarnings;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/DepositedEarnings;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/ServiceProvidedEarnings;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ProviderEarnings {
    private ProviderEarnings() {
    }

    public /* synthetic */ ProviderEarnings(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract DateTime getActualSettlementEpochSeconds();

    public abstract Money getAmount();

    public abstract DateTime getEarningCreationEpochSeconds();

    public abstract String getIdentifier();

    public abstract EarningsStatus getPaymentStatus();

    public abstract DateTime getPlannedSettlementEpochSeconds();

    public abstract EarningsType getType();
}
