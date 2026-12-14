package com.amazon.rabbit.android.business.tasks;

import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes28.dex */
public abstract class VerifyOtpCallback extends BaseRequestCallback {
    public VerifyOtpCallback(Context context, Handler handler) {
        super(context, handler);
    }

    public VerifyOtpCallback(Fragment fragment, Handler handler) {
        super(fragment, handler);
    }

    public void onNetworkFailureWhenVerifyingOtp() {
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.VerifyOtpCallback.1
            @Override // java.lang.Runnable
            public void run() {
                VerifyOtpCallback.this.postNetworkFailureWhenVerifyingOtp();
            }
        });
    }

    public void onOtpVerificationFailedDueToServiceFailure() {
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.VerifyOtpCallback.4
            @Override // java.lang.Runnable
            public void run() {
                VerifyOtpCallback.this.postVerifyOtpFailedDueToServiceFailure();
            }
        });
    }

    public void onOtpVerificationFailedDueToWrongOtp() {
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.VerifyOtpCallback.3
            @Override // java.lang.Runnable
            public void run() {
                VerifyOtpCallback.this.postOtpVerificationFailedDueToWrongOtp();
            }
        });
    }

    public void onOtpVerificationSucceeded() {
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.VerifyOtpCallback.2
            @Override // java.lang.Runnable
            public void run() {
                VerifyOtpCallback.this.postOtpVerificationSucceeded();
            }
        });
    }

    public abstract void postNetworkFailureWhenVerifyingOtp();

    public abstract void postOtpVerificationFailedDueToWrongOtp();

    public abstract void postOtpVerificationSucceeded();

    public abstract void postVerifyOtpFailedDueToServiceFailure();
}
