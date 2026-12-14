package com.amazon.rabbit.payments.common.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CodPaymentMetricsConstants.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/payments/common/metrics/CodPaymentMetricsConstants;", "", "<init>", "()V", "CashLoadMetrics", "CODPaymentEventMetrics", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodPaymentMetricsConstants {
    public static final CodPaymentMetricsConstants INSTANCE = new CodPaymentMetricsConstants();

    /* JADX INFO: compiled from: CodPaymentMetricsConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/payments/common/metrics/CodPaymentMetricsConstants$CODPaymentEventMetrics;", "", "<init>", "(Ljava/lang/String;I)V", "COD_EVENT_NOT_SENT_BLOCKED_BY_WEBLAB", "COD_EVENT_NOT_SENT_NO_TRS_BLOCKED_BY_WEBLAB", "COD_PAYLINK_EVENT_NOT_SENT_BLOCKED_BY_WEBLAB", "COD_EVENT_SENT", "COD_EVENT_NOT_SENT_NO_TRS", "COD_EVENT_NOT_SENT", "COD_PAYLINK_EVENT_NOT_SENT_INVALID_CURRENCY", "COD_PAYLINK_EVENT_SENT", "COD_PAYLINK_EVENT_NOT_SENT", "COD_EXECUTION_DETAILS_ENRICHMENT_SUCCESS", "COD_EXECUTION_DETAILS_ENRICHMENT_FAILURE", "COD_ZERO_BALANCE_SUBSTOP", "COD_INELIGIBLE_TRANSPORT_REQUEST", "COD_CASHLOAD_INVALIDATED_ON_CARD_PAYMENT", "COD_CASH_CHANGE_INVALIDATED_ON_CARD_PAYMENT", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CODPaymentEventMetrics {
        COD_EVENT_NOT_SENT_BLOCKED_BY_WEBLAB,
        COD_EVENT_NOT_SENT_NO_TRS_BLOCKED_BY_WEBLAB,
        COD_PAYLINK_EVENT_NOT_SENT_BLOCKED_BY_WEBLAB,
        COD_EVENT_SENT,
        COD_EVENT_NOT_SENT_NO_TRS,
        COD_EVENT_NOT_SENT,
        COD_PAYLINK_EVENT_NOT_SENT_INVALID_CURRENCY,
        COD_PAYLINK_EVENT_SENT,
        COD_PAYLINK_EVENT_NOT_SENT,
        COD_EXECUTION_DETAILS_ENRICHMENT_SUCCESS,
        COD_EXECUTION_DETAILS_ENRICHMENT_FAILURE,
        COD_ZERO_BALANCE_SUBSTOP,
        COD_INELIGIBLE_TRANSPORT_REQUEST,
        COD_CASHLOAD_INVALIDATED_ON_CARD_PAYMENT,
        COD_CASH_CHANGE_INVALIDATED_ON_CARD_PAYMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CODPaymentEventMetrics> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CodPaymentMetricsConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/payments/common/metrics/CodPaymentMetricsConstants$CashLoadMetrics;", "", "<init>", "(Ljava/lang/String;I)V", "CASHLOAD_ELIGIBLE", "CASHLOAD_ELIGIBLE_WITH_MISSING_OWNER_INFORMATION", "MISSING_OWNER_CUSTOMER_INFORMATION", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CashLoadMetrics {
        CASHLOAD_ELIGIBLE,
        CASHLOAD_ELIGIBLE_WITH_MISSING_OWNER_INFORMATION,
        MISSING_OWNER_CUSTOMER_INFORMATION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CashLoadMetrics> getEntries() {
            return $ENTRIES;
        }
    }

    private CodPaymentMetricsConstants() {
    }
}
