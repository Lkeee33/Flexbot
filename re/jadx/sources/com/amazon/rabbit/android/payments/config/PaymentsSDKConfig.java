package com.amazon.rabbit.android.payments.config;

import kotlin.Metadata;

/* JADX INFO: compiled from: PaymentsSDKConfig.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/payments/config/PaymentsSDKConfig;", "", "<init>", "()V", "checkStatusPollingInterval", "", "getCheckStatusPollingInterval", "()I", "setCheckStatusPollingInterval", "(I)V", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaymentsSDKConfig {
    private int checkStatusPollingInterval = 30000;

    public final int getCheckStatusPollingInterval() {
        return this.checkStatusPollingInterval;
    }

    public final void setCheckStatusPollingInterval(int i2) {
        this.checkStatusPollingInterval = i2;
    }
}
