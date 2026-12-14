package com.amazon.rabbit.android.business.otpverification;

import com.amazon.rabbit.android.business.tasks.Callback;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.data.tcs.TcsGateway;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.transcommunication.CommunicationMedium;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes28.dex */
public class RequestOtpRunnable implements Runnable {
    private static final String TAG = "RequestOtpRunnable";
    private final String mCodeHandle;
    private final String mCountryCode;
    private final String mMarketplaceId;
    private final String mPhoneNumber;
    private final Callback<String, Integer> mRequestOTPCallback;
    private final TcsGateway mTcsGateway;

    public RequestOtpRunnable(TcsGateway tcsGateway, Callback<String, Integer> callback, String str, String str2, String str3, String str4) {
        this.mTcsGateway = (TcsGateway) Preconditions.checkNotNull(tcsGateway, "tcsGateway must be provided");
        this.mRequestOTPCallback = (Callback) Preconditions.checkNotNull(callback, "requestOTPCallback must be provided");
        this.mMarketplaceId = (String) Preconditions.checkNotNull(str, "marketplaceId must be provided");
        this.mCountryCode = (String) Preconditions.checkNotNull(str2, "countryCode must be provided");
        this.mPhoneNumber = (String) Preconditions.checkNotNull(str3, "phoneNumber must be provided");
        this.mCodeHandle = (String) Preconditions.checkNotNull(str4, "codeHandle must be provided");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String strInitiateOTPVerification = this.mTcsGateway.initiateOTPVerification(this.mMarketplaceId, CommunicationMedium.SMS, this.mCountryCode, this.mPhoneNumber, this.mCodeHandle);
            if (strInitiateOTPVerification != null) {
                this.mRequestOTPCallback.onSuccess(strInitiateOTPVerification);
            } else {
                this.mRequestOTPCallback.onRequestFailed(null, ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION);
            }
        } catch (GatewayException unused) {
            this.mRequestOTPCallback.onRequestFailed(null, ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION);
        } catch (NetworkFailureException unused2) {
            this.mRequestOTPCallback.onNetworkFailure();
        }
    }
}
