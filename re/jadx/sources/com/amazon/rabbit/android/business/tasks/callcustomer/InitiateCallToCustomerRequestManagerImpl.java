package com.amazon.rabbit.android.business.tasks.callcustomer;

import com.amazon.transcommunication.CallMetadataType;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class InitiateCallToCustomerRequestManagerImpl implements InitiateCallToCustomerRequestManager {
    private final InitiateCallToCustomerRunnableFactory mInitiateCallToCustomerRunnableFactory;
    private final Executor mThreadPool;

    @Inject
    public InitiateCallToCustomerRequestManagerImpl(Executor executor, InitiateCallToCustomerRunnableFactory initiateCallToCustomerRunnableFactory) {
        this.mThreadPool = (Executor) Preconditions.checkNotNull(executor, "threadPool must be provided");
        this.mInitiateCallToCustomerRunnableFactory = initiateCallToCustomerRunnableFactory;
    }

    @Override // com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRequestManager
    public void submitInitiateCallToCustomerRequest(String str, String str2, String str3, Map<CallMetadataType, String> map, InitiateCallToCustomerRequestCallback initiateCallToCustomerRequestCallback) {
        if (initiateCallToCustomerRequestCallback == null) {
            return;
        }
        this.mThreadPool.execute(this.mInitiateCallToCustomerRunnableFactory.create(str, str2, str3, map, initiateCallToCustomerRequestCallback));
    }
}
