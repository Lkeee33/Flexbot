package com.amazon.rabbit.android.payments.sdk.requests;

import com.amazon.rabbit.android.payments.mposprovider.mpos.ezetap.EzeTapPaymentRequest;
import com.amazon.rabbit.android.payments.sdk.util.MposPaymentRequest;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MposPaymentRequestGenerator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \b2\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/requests/MposPaymentRequestGenerator;", "", "<init>", "()V", "createPaymentRequest", "Lcom/amazon/rabbit/android/payments/mposprovider/mpos/ezetap/EzeTapPaymentRequest;", "mposPaymentRequest", "Lcom/amazon/rabbit/android/payments/sdk/util/MposPaymentRequest;", "Companion", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MposPaymentRequestGenerator {
    private static final String TAG = "MposPaymentRequestGenerator";

    @Inject
    public MposPaymentRequestGenerator() {
    }

    public final EzeTapPaymentRequest createPaymentRequest(MposPaymentRequest mposPaymentRequest) {
        Intrinsics.checkNotNullParameter(mposPaymentRequest, "mposPaymentRequest");
        EzeTapPaymentRequest.Builder builder = new EzeTapPaymentRequest.Builder();
        builder.withActivity(mposPaymentRequest.getActivity());
        builder.withCustomerMobileNumber(mposPaymentRequest.getCustomerMobileNumber());
        builder.withBalanceDue(mposPaymentRequest.getBalanceDue());
        builder.withRequestCode(mposPaymentRequest.getRequestCode());
        builder.withTrackingId(mposPaymentRequest.getTrackingId());
        builder.withAdditionalTrackingIds(mposPaymentRequest.getAdditionalTrackingIds());
        return builder.build();
    }
}
