package com.amazon.rabbit.android.payments.sdk.dagger;

import com.amazon.rabbit.android.payments.presentation.paymentmethodselection.SelectPaymentMethodBuilder;
import com.amazon.rabbit.android.payments.presentation.paymentmethodselection.SelectPaymentMethodFragment;
import com.amazon.rabbit.android.payments.presentation.paymentsummary.ReviewPaymentSummaryBuilder;
import com.amazon.rabbit.android.payments.presentation.paymentsummary.ReviewPaymentSummaryFragment;
import com.amazon.rabbit.android.payments.sdk.data.PendingCashStateMachineDataSynchronizer;
import com.amazon.rabbit.android.payments.sdk.data.PendingCashStateMachineProvider;
import com.amazon.rabbit.android.payments.sdk.presentation.pendingcash.PendingCashBuilder;
import com.amazon.rabbit.android.payments.sdk.presentation.pendingcash.PendingCashTaskHandlerBuilder;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: PaymentsSDKModule.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/dagger/PaymentsSDKModule;", "", "<init>", "()V", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {PendingCashStateMachineProvider.class, PendingCashStateMachineDataSynchronizer.class, PendingCashTaskHandlerBuilder.class, PendingCashBuilder.class, ReviewPaymentSummaryBuilder.class, ReviewPaymentSummaryFragment.class, SelectPaymentMethodBuilder.class, SelectPaymentMethodFragment.class}, library = true)
public final class PaymentsSDKModule {
}
