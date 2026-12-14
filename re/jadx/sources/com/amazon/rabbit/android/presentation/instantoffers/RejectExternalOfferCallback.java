package com.amazon.rabbit.android.presentation.instantoffers;

import com.amazon.omwbuseyservice.offers.RejectReason;
import com.amazon.rabbit.android.business.tasks.Callback;

/* JADX INFO: loaded from: classes9.dex */
public class RejectExternalOfferCallback implements Callback<RejectReason, InstantOfferResponseCode> {
    private static final String TAG = "RejectExternalOfferCallback";
    private final InstantOffersContract.Presenter mPresenter;

    public RejectExternalOfferCallback(InstantOffersContract.Presenter presenter) {
        this.mPresenter = presenter;
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onExecutionStart() {
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onNetworkFailure() {
        this.mPresenter.onNetworkFailed();
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onRequestFailed(InstantOfferResponseCode instantOfferResponseCode, int i2) {
        this.mPresenter.onRequestFailure(i2);
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public void onSuccess(RejectReason rejectReason) {
        this.mPresenter.onRejectInstantOfferSuccess(rejectReason);
    }
}
