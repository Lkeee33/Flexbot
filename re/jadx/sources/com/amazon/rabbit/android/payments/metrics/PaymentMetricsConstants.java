package com.amazon.rabbit.android.payments.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PaymentMetricsConstants.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/payments/metrics/PaymentMetricsConstants;", "", "<init>", "()V", "CASHLOAD_LIMIT_ERROR_DESCRIPTION", "", "CASHLOAD_MONTHLY_LIMIT_EXHAUSTED_DESCRIPTION", "CASHLOAD_MONTHLY_LIMIT_AVAILABLE_DESCRIPTION", "PaymentUIElements", "ErrorTypes", "PaymentAttributes", "PaymentItemType", "PaymentStatus", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaymentMetricsConstants {
    public static final String CASHLOAD_LIMIT_ERROR_DESCRIPTION = "Cash change is greater than customer's cash load limit. cash_change_returned represents change due and magnitude represents cashload limit of the customer";
    public static final String CASHLOAD_MONTHLY_LIMIT_AVAILABLE_DESCRIPTION = "Monthly cash load limit available; magnitude represents remaining loadable balance.";
    public static final String CASHLOAD_MONTHLY_LIMIT_EXHAUSTED_DESCRIPTION = "Monthly cash load limit exhausted (loadableBalance == 0); cash load option disabled.";
    public static final PaymentMetricsConstants INSTANCE = new PaymentMetricsConstants();

    /* JADX INFO: compiled from: PaymentMetricsConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/payments/metrics/PaymentMetricsConstants$ErrorTypes;", "", "<init>", "(Ljava/lang/String;I)V", "CASHLOAD_LIMIT_EXCEEDED", "KYC_UPGRADE_FAILED", "CASHLOAD_MONTHLY_LIMIT_EXHAUSTED", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ErrorTypes {
        CASHLOAD_LIMIT_EXCEEDED,
        KYC_UPGRADE_FAILED,
        CASHLOAD_MONTHLY_LIMIT_EXHAUSTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ErrorTypes> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PaymentMetricsConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/payments/metrics/PaymentMetricsConstants$PaymentAttributes;", "", "<init>", "(Ljava/lang/String;I)V", "LEGACY_PAYMENT_SUMMARY_REVIEW", "PAYMENT_SUMMARY_REVIEW", "LEGACY_PAYMENT_METHOD_SELECTION", "PAYMENT_METHOD_SELECTION", "LEGACY_PAYMENT_CASH_COLLECTION", "PAYMENT_CASH_COLLECTION", "OVD_VERIFICATION_REQUIRED", "RETURN_CHANGE", "CASH_LOAD", "KYC_UPGRADE", "PAYMENT_CARD_COLLECTION", "CASHLOAD_MONTHLY_LIMIT_AVAILABLE", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PaymentAttributes {
        LEGACY_PAYMENT_SUMMARY_REVIEW,
        PAYMENT_SUMMARY_REVIEW,
        LEGACY_PAYMENT_METHOD_SELECTION,
        PAYMENT_METHOD_SELECTION,
        LEGACY_PAYMENT_CASH_COLLECTION,
        PAYMENT_CASH_COLLECTION,
        OVD_VERIFICATION_REQUIRED,
        RETURN_CHANGE,
        CASH_LOAD,
        KYC_UPGRADE,
        PAYMENT_CARD_COLLECTION,
        CASHLOAD_MONTHLY_LIMIT_AVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PaymentAttributes> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PaymentMetricsConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/payments/metrics/PaymentMetricsConstants$PaymentItemType;", "", "<init>", "(Ljava/lang/String;I)V", "TOTAL_DUE", "PAID_BY_PAYLINK", "PAID_AT_DOORSTEP", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PaymentItemType {
        TOTAL_DUE,
        PAID_BY_PAYLINK,
        PAID_AT_DOORSTEP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PaymentItemType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PaymentMetricsConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/payments/metrics/PaymentMetricsConstants$PaymentStatus;", "", "<init>", "(Ljava/lang/String;I)V", "PAYMENT_COMPLETED", "PAYMENT_PENDING", "PAYMENT_FAILED", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PaymentStatus {
        PAYMENT_COMPLETED,
        PAYMENT_PENDING,
        PAYMENT_FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PaymentStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PaymentMetricsConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/metrics/PaymentMetricsConstants$PaymentUIElements;", "", "<init>", "(Ljava/lang/String;I)V", "PAYMENT_SUMMARY_BUTTON", "CASH_COLLECTION_BUTTON", "CASH_COLLECTION_EXACT_AMOUNT_BUTTON", "CARD_COLLECTION_BUTTON", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PaymentUIElements {
        PAYMENT_SUMMARY_BUTTON,
        CASH_COLLECTION_BUTTON,
        CASH_COLLECTION_EXACT_AMOUNT_BUTTON,
        CARD_COLLECTION_BUTTON;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PaymentUIElements> getEntries() {
            return $ENTRIES;
        }
    }

    private PaymentMetricsConstants() {
    }
}
