package com.amazon.rabbit.android.payments.sdk.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes9.dex */
public final class PaymentsSDKModule$$ModuleAdapter extends ModuleAdapter<PaymentsSDKModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.payments.sdk.data.PendingCashStateMachineProvider", "members/com.amazon.rabbit.android.payments.sdk.data.PendingCashStateMachineDataSynchronizer", "members/com.amazon.rabbit.android.payments.sdk.presentation.pendingcash.PendingCashTaskHandlerBuilder", "members/com.amazon.rabbit.android.payments.sdk.presentation.pendingcash.PendingCashBuilder", "members/com.amazon.rabbit.android.payments.presentation.paymentsummary.ReviewPaymentSummaryBuilder", "members/com.amazon.rabbit.android.payments.presentation.paymentsummary.ReviewPaymentSummaryFragment", "members/com.amazon.rabbit.android.payments.presentation.paymentmethodselection.SelectPaymentMethodBuilder", "members/com.amazon.rabbit.android.payments.presentation.paymentmethodselection.SelectPaymentMethodFragment"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public PaymentsSDKModule$$ModuleAdapter() {
        super(PaymentsSDKModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public PaymentsSDKModule newModule() {
        return new PaymentsSDKModule();
    }
}
