package com.amazon.rabbit.lmp.earnings.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: MetricConstants.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/metrics/MetricConstants;", "", "<init>", "()V", "MetricKeys", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetricConstants {
    public static final MetricConstants INSTANCE = new MetricConstants();

    /* JADX INFO: compiled from: MetricConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/metrics/MetricConstants$MetricKeys;", "", "<init>", "()V", "OPERATION_GET_EARNINGS_SUMMARY", "", "OPERATION_GET_EARNINGS_ITEMIZED", "OPERATION_GET_SIMPSON_CONFIG", "OPERATION_GET_BANNERS", "OPERATION_GET_CASHOUT_ELIGIBILITY", "OPERATION_GET_SUPPORTED_PAYMENT_CHANNELS", "OPERATION_INITITATE_PROVIDER_CASHOUT", "OPERATION_GET_BELIZE_EARNINGS_SUMMARY", "OPERATION_GET_BLOCK_DETAILS", "OPERATION_GET_EARNINGS_FOR_INVOICE", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MetricKeys {
        public static final MetricKeys INSTANCE = new MetricKeys();
        public static final String OPERATION_GET_BANNERS = "Operation_LMP_EV_Get_Banners";
        public static final String OPERATION_GET_BELIZE_EARNINGS_SUMMARY = "Operation_LMP_EV_Get_Belize_Earnings_Summary";
        public static final String OPERATION_GET_BLOCK_DETAILS = "Operation_LMP_EV_Get_Block_Details";
        public static final String OPERATION_GET_CASHOUT_ELIGIBILITY = "Operation_LMP_EV_Get_Cashout_Eligibility";
        public static final String OPERATION_GET_EARNINGS_FOR_INVOICE = "Operation_LMP_EV_Get_Earnings_For_Invoice";
        public static final String OPERATION_GET_EARNINGS_ITEMIZED = "Operation_LMP_EV_Get_Earnings_Itemized";
        public static final String OPERATION_GET_EARNINGS_SUMMARY = "Operation_LMP_EV_Get_Earnings_Summary";
        public static final String OPERATION_GET_SIMPSON_CONFIG = "Operation_LMP_EV_GET_Simpson_Config";
        public static final String OPERATION_GET_SUPPORTED_PAYMENT_CHANNELS = "Operation_LMP_EV_Get_Supported_Payment_Channels";
        public static final String OPERATION_INITITATE_PROVIDER_CASHOUT = "Operation_LMP_EV_Initiate_Provider_Cashout";

        private MetricKeys() {
        }
    }

    private MetricConstants() {
    }
}
