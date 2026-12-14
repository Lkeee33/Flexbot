package com.amazon.rabbit.android.payments.rabbitinterface;

import com.amazon.rabbit.android.payments.model.EntityPaymentStatusRequest;
import com.amazon.rabbit.android.payments.model.EntityPaymentStatusResponse;
import com.amazon.rabbit.android.payments.model.KYCWorkflowRequest;
import com.amazon.rabbit.android.payments.model.PaymentWorkflowRequest;

/* JADX INFO: loaded from: classes9.dex */
public interface PaymentsSDK {

    public interface Callbacks {
        void onCheckStatusComplete(EntityPaymentStatusResponse entityPaymentStatusResponse);
    }

    EntityPaymentStatusResponse checkEntityPaymentStatus(EntityPaymentStatusRequest entityPaymentStatusRequest);

    void startKYCWorkflow(KYCWorkflowRequest kYCWorkflowRequest);

    void startPaymentWorkflow(PaymentWorkflowRequest paymentWorkflowRequest);
}
