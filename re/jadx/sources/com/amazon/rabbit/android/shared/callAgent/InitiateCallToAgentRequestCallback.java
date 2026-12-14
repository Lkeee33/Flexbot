package com.amazon.rabbit.android.shared.callAgent;

/* JADX INFO: loaded from: classes11.dex */
public interface InitiateCallToAgentRequestCallback {
    void onInitiateCallToAgentRequestFailed(int i2);

    void onInitiateCallToAgentRequestSucceeded(Long l2);

    void onNetworkFailure();
}
