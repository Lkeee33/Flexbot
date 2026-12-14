package com.amazon.rabbit.android.shared.callAgent;

import com.amazon.transcommunication.CallMetadataType;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public interface InitiateCallToAgentRequestExecutor {
    void executeInitiateCallToAgentRequest(String str, String str2, Map<CallMetadataType, String> map, InitiateCallToAgentRequestCallback initiateCallToAgentRequestCallback);
}
