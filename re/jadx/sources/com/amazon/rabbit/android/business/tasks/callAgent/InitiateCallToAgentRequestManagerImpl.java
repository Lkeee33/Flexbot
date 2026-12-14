package com.amazon.rabbit.android.business.tasks.callAgent;

import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestCallback;
import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestManager;
import com.amazon.transcommunication.CallMetadataType;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class InitiateCallToAgentRequestManagerImpl implements InitiateCallToAgentRequestManager {
    private final InitiateCallToAgentRunnableFactory mInitiateCallToAgentRunnableFactory;
    private final Executor mThreadPool;

    @Inject
    public InitiateCallToAgentRequestManagerImpl(Executor executor, InitiateCallToAgentRunnableFactory initiateCallToAgentRunnableFactory) {
        this.mThreadPool = (Executor) Preconditions.checkNotNull(executor, "threadPool must be provided");
        this.mInitiateCallToAgentRunnableFactory = initiateCallToAgentRunnableFactory;
    }

    @Override // com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestManager
    public void submitInitiateCallToAgentRequest(String str, String str2, Map<CallMetadataType, String> map, InitiateCallToAgentRequestCallback initiateCallToAgentRequestCallback) {
        if (initiateCallToAgentRequestCallback == null) {
            return;
        }
        this.mThreadPool.execute(this.mInitiateCallToAgentRunnableFactory.create(str, str2, map, initiateCallToAgentRequestCallback));
    }
}
