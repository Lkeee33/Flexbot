package com.amazon.rabbit.android.business.tasks.callcustomer;

import android.os.Handler;
import android.os.Looper;
import com.amazon.transcommunication.CallMetadataType;
import com.google.common.base.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class InitiateCallToCustomerRunnable implements Runnable, InitiateCallToCustomerRequestCallback {
    private final Map<CallMetadataType, String> mCallMetadata;
    private final InitiateCallToCustomerRequestCallback mCallback;
    private final String mCustomerCountryCode;
    private final String mCustomerPhoneNumber;
    private final String mCustomerStateCode;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final InitiateCallToCustomerRequestExecutor mInitiateCallToCustomerRequestExecutor;

    public InitiateCallToCustomerRunnable(InitiateCallToCustomerRequestExecutor initiateCallToCustomerRequestExecutor, String str, String str2, String str3, Map<CallMetadataType, String> map, InitiateCallToCustomerRequestCallback initiateCallToCustomerRequestCallback) {
        this.mInitiateCallToCustomerRequestExecutor = initiateCallToCustomerRequestExecutor;
        this.mCustomerPhoneNumber = (String) Preconditions.checkNotNull(str, "customerPhoneNumber must be provided");
        this.mCustomerCountryCode = (String) Preconditions.checkNotNull(str2, "customerCountryCode must be provided");
        this.mCustomerStateCode = str3;
        this.mCallback = (InitiateCallToCustomerRequestCallback) Preconditions.checkNotNull(initiateCallToCustomerRequestCallback, "callback must be provided");
        this.mCallMetadata = map;
    }

    @Override // com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRequestCallback
    public void onInitiateCallToCustomerRequestFailed(final String str, final int i2) {
        this.mHandler.post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRunnable.3
            @Override // java.lang.Runnable
            public void run() {
                InitiateCallToCustomerRunnable.this.mCallback.onInitiateCallToCustomerRequestFailed(str, i2);
            }
        });
    }

    @Override // com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRequestCallback
    public void onInitiateCallToCustomerRequestSucceeded(final String str) {
        this.mHandler.post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRunnable.2
            @Override // java.lang.Runnable
            public void run() {
                InitiateCallToCustomerRunnable.this.mCallback.onInitiateCallToCustomerRequestSucceeded(str);
            }
        });
    }

    @Override // com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRequestCallback
    public void onNetworkFailure(final String str) {
        this.mHandler.post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                InitiateCallToCustomerRunnable.this.mCallback.onNetworkFailure(str);
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mInitiateCallToCustomerRequestExecutor.executeInitiateCallToCustomerRequest(this.mCustomerPhoneNumber, this.mCustomerCountryCode, this.mCustomerStateCode, this.mCallMetadata, this);
    }
}
