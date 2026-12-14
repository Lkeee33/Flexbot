package com.amazon.rabbit.android.business.tasks.callcustomer;

import com.amazon.transcommunication.CallMetadataType;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class InitiateCallToCustomerRunnableFactory {
    private final Provider<InitiateCallToCustomerRequestExecutor> initiateCallToCustomerRequestExecutorProvider;

    @Inject
    public InitiateCallToCustomerRunnableFactory(Provider<InitiateCallToCustomerRequestExecutor> provider) {
        this.initiateCallToCustomerRequestExecutorProvider = provider;
    }

    public InitiateCallToCustomerRunnable create(String str, String str2, String str3, Map<CallMetadataType, String> map, InitiateCallToCustomerRequestCallback initiateCallToCustomerRequestCallback) {
        return new InitiateCallToCustomerRunnable(this.initiateCallToCustomerRequestExecutorProvider.get(), str, str2, str3, map, initiateCallToCustomerRequestCallback);
    }
}
