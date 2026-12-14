package com.amazon.rabbit.android.business.tasks.callAgent;

import android.os.Handler;
import android.os.Looper;
import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestCallback;
import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestExecutor;
import com.amazon.transcommunication.CallMetadataType;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.Objects;
import org.maplibre.android.maps.MapView$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes28.dex */
public class InitiateCallToAgentRunnable implements Runnable, InitiateCallToAgentRequestCallback {
    private final Map<CallMetadataType, String> mCallMetadata;
    private final InitiateCallToAgentRequestCallback mCallback;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final InitiateCallToAgentRequestExecutor mInitiateCallToAgentRequestExecutor;
    private final String mOrderId;
    private final String mScannableTrackingId;

    public InitiateCallToAgentRunnable(InitiateCallToAgentRequestExecutor initiateCallToAgentRequestExecutor, String str, String str2, Map<CallMetadataType, String> map, InitiateCallToAgentRequestCallback initiateCallToAgentRequestCallback) {
        this.mInitiateCallToAgentRequestExecutor = initiateCallToAgentRequestExecutor;
        this.mOrderId = (String) Preconditions.checkNotNull(str, "orderId must be provided");
        this.mScannableTrackingId = (String) Preconditions.checkNotNull(str2, "scannableTrackingId must be provided");
        this.mCallback = (InitiateCallToAgentRequestCallback) Preconditions.checkNotNull(initiateCallToAgentRequestCallback, "callback must be provided");
        this.mCallMetadata = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInitiateCallToAgentRequestFailed$1(int i2) {
        this.mCallback.onInitiateCallToAgentRequestFailed(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInitiateCallToAgentRequestSucceeded$0(Long l2) {
        this.mCallback.onInitiateCallToAgentRequestSucceeded(l2);
    }

    @Override // com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestCallback
    public void onInitiateCallToAgentRequestFailed(final int i2) {
        this.mHandler.post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.callAgent.InitiateCallToAgentRunnable$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onInitiateCallToAgentRequestFailed$1(i2);
            }
        });
    }

    @Override // com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestCallback
    public void onInitiateCallToAgentRequestSucceeded(final Long l2) {
        this.mHandler.post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.callAgent.InitiateCallToAgentRunnable$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onInitiateCallToAgentRequestSucceeded$0(l2);
            }
        });
    }

    @Override // com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestCallback
    public void onNetworkFailure() {
        Handler handler = this.mHandler;
        InitiateCallToAgentRequestCallback initiateCallToAgentRequestCallback = this.mCallback;
        Objects.requireNonNull(initiateCallToAgentRequestCallback);
        handler.post(new MapView$$ExternalSyntheticLambda0(initiateCallToAgentRequestCallback, 1));
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mInitiateCallToAgentRequestExecutor.executeInitiateCallToAgentRequest(this.mOrderId, this.mScannableTrackingId, this.mCallMetadata, this);
    }
}
