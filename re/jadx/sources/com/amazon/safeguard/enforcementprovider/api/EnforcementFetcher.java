package com.amazon.safeguard.enforcementprovider.api;

import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EnforcementFetcher.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/enforcementprovider/api/EnforcementFetcher;", "", "fetchEnforcements", "", "provider", "Lcom/amazon/safeguard/enforcementprovider/api/EnforcementProvider;", TelemetryAlertPayloadKey.START_TIMESTAMP, "", "endTimestamp", "(Lcom/amazon/safeguard/enforcementprovider/api/EnforcementProvider;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enforcement-provider-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EnforcementFetcher {
    Object fetchEnforcements(EnforcementProvider enforcementProvider, long j2, long j3, Continuation<? super Unit> continuation);
}
