package com.amazon.rabbit.android.data.payments.gateway;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.data.payments.model.UserPaymentInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: PaymentGateway.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/payments/gateway/PaymentGateway;", "", "getUserPaymentInfo", "Lcom/amazon/rabbit/android/data/payments/model/UserPaymentInfo;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PaymentGateway {
    UserPaymentInfo getUserPaymentInfo() throws GatewayException, NetworkFailureException;
}
