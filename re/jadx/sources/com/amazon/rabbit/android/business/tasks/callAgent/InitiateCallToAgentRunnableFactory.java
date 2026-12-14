package com.amazon.rabbit.android.business.tasks.callAgent;

import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestCallback;
import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestExecutor;
import com.amazon.transcommunication.CallMetadataType;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class InitiateCallToAgentRunnableFactory {
    private final Provider<InitiateCallToAgentRequestExecutor> initiateCallToAgentRequestExecutorProvider;

    @Inject
    public InitiateCallToAgentRunnableFactory(Provider<InitiateCallToAgentRequestExecutor> provider) {
        this.initiateCallToAgentRequestExecutorProvider = provider;
    }

    public InitiateCallToAgentRunnable create(String str, String str2, Map<CallMetadataType, String> map, InitiateCallToAgentRequestCallback initiateCallToAgentRequestCallback) {
        return new InitiateCallToAgentRunnable(this.initiateCallToAgentRequestExecutorProvider.get(), str, str2, map, initiateCallToAgentRequestCallback);
    }
}
