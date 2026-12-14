package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import com.amazon.invoicetransactionaggregator.model.EarningsStatus;
import com.amazon.invoicetransactionaggregator.model.EarningsType;
import com.amazon.invoicetransactionaggregator.model.PaymentScheduleType;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import com.amazon.rabbit.lmp.earnings.data.gson.ProviderEarningsInternalTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: ProviderEarningsInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@JsonAdapter(ProviderEarningsInternalTypeAdapterFactory.class)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020#J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020#J\u0006\u0010)\u001a\u00020#J\u0006\u0010*\u001a\u00020#J\u0006\u0010+\u001a\u00020#J\u0006\u0010,\u001a\u00020#J\u0006\u0010-\u001a\u00020#J\u0006\u0010.\u001a\u00020#J\b\u0010/\u001a\u0004\u0018\u00010\u0005J\b\u00100\u001a\u0004\u0018\u00010\u0005J\b\u00101\u001a\u0004\u0018\u00010\u0005J\b\u00102\u001a\u0004\u0018\u00010\u0005R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R \u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0012\u0010\u001c\u001a\u00020\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0007\u0082\u0001\u0003345¨\u00066"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "", "<init>", "()V", "identifier", "", "getIdentifier", "()Ljava/lang/String;", "type", "Lcom/amazon/invoicetransactionaggregator/model/EarningsType;", "getType", "()Lcom/amazon/invoicetransactionaggregator/model/EarningsType;", "status", "Lcom/amazon/invoicetransactionaggregator/model/EarningsStatus;", "getStatus", "()Lcom/amazon/invoicetransactionaggregator/model/EarningsStatus;", "earningsDate", "Lorg/joda/time/DateTime;", "getEarningsDate", "()Lorg/joda/time/DateTime;", "settlementTime", "getSettlementTime", "additionalMetadata", "", "getAdditionalMetadata", "()Ljava/util/Map;", "actualSettlementTime", "getActualSettlementTime", "amount", "Lcom/amazon/rabbit/android/data/currency/Money;", "getAmount", "()Lcom/amazon/rabbit/android/data/currency/Money;", "paymentPreference", "getPaymentPreference", "shouldShowTips", "", "shouldShowTipsSeparately", "isPaymentSettled", "isPaymentNotSettled", "isInstantPayment", "isInstantPaymentScheduled", "isInstantCashoutScheduled", "isInstantCashoutSettled", "isNDCashoutScheduled", "isNDCashoutSettled", "isPaymentScheduled", "isCashout", "getTransactionFee", "getDepositBlurb", "getFinalAmount", "getInvoiceCount", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/AdjustmentEarningsInternal;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/DepositedEarningsInternal;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SPEarningsInternal;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ProviderEarningsInternal {
    private ProviderEarningsInternal() {
    }

    public /* synthetic */ ProviderEarningsInternal(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract DateTime getActualSettlementTime();

    public abstract Map<String, String> getAdditionalMetadata();

    public abstract Money getAmount();

    public final String getDepositBlurb() {
        Map<String, String> additionalMetadata = getAdditionalMetadata();
        if (additionalMetadata != null) {
            return additionalMetadata.get("depositBlurb");
        }
        return null;
    }

    public abstract DateTime getEarningsDate();

    public final String getFinalAmount() {
        Map<String, String> additionalMetadata = getAdditionalMetadata();
        if (additionalMetadata != null) {
            return additionalMetadata.get(EarningsConstants.FINAl_AMOUNT);
        }
        return null;
    }

    public abstract String getIdentifier();

    public final String getInvoiceCount() {
        Map<String, String> additionalMetadata = getAdditionalMetadata();
        if (additionalMetadata != null) {
            return additionalMetadata.get(EarningsConstants.INVOICE_COUNT);
        }
        return null;
    }

    public abstract String getPaymentPreference();

    public abstract DateTime getSettlementTime();

    public abstract EarningsStatus getStatus();

    public final String getTransactionFee() {
        Map<String, String> additionalMetadata = getAdditionalMetadata();
        if (additionalMetadata != null) {
            return additionalMetadata.get("transactionFee");
        }
        return null;
    }

    public abstract EarningsType getType();

    public final boolean isCashout() {
        return isInstantCashoutSettled() || isNDCashoutSettled();
    }

    public final boolean isInstantCashoutScheduled() {
        return Intrinsics.areEqual(getPaymentPreference(), EarningsConstants.INSTANT_CASHOUT_SCHEDULED);
    }

    public final boolean isInstantCashoutSettled() {
        return Intrinsics.areEqual(getPaymentPreference(), EarningsConstants.INSTANT_CASHOUT);
    }

    public final boolean isInstantPayment() {
        return Intrinsics.areEqual(getPaymentPreference(), PaymentScheduleType.INSTANT.toString());
    }

    public final boolean isInstantPaymentScheduled() {
        return Intrinsics.areEqual(getPaymentPreference(), EarningsConstants.INSTANT_SCHEDULED);
    }

    public final boolean isNDCashoutScheduled() {
        return Intrinsics.areEqual(getPaymentPreference(), EarningsConstants.CASHOUT_SCHEDULED);
    }

    public final boolean isNDCashoutSettled() {
        return Intrinsics.areEqual(getPaymentPreference(), EarningsConstants.CASHOUT);
    }

    public final boolean isPaymentNotSettled() {
        return !isPaymentSettled();
    }

    public final boolean isPaymentScheduled() {
        return isInstantCashoutScheduled() || isNDCashoutScheduled();
    }

    public final boolean isPaymentSettled() {
        return getStatus() == EarningsStatus.SETTLED && getActualSettlementTime() != null;
    }

    public final boolean shouldShowTips() {
        Map<String, String> additionalMetadata = getAdditionalMetadata();
        return Intrinsics.areEqual(additionalMetadata != null ? additionalMetadata.get(EarningsConstants.EARNINGS_FLAG_KEY) : null, "V2");
    }

    public final boolean shouldShowTipsSeparately() {
        Map<String, String> additionalMetadata = getAdditionalMetadata();
        return Intrinsics.areEqual(additionalMetadata != null ? additionalMetadata.get(EarningsConstants.EARNINGS_FLAG_KEY) : null, EarningsConstants.EARNINGS_FLAG_TIP_EARNINGS_SEPARATE_VERSION);
    }
}
