package com.amazon.rabbit.android.remoteconfig;

import android.os.SystemClock;
import com.amazon.rabbit.remoteconfig.ElapsedRealtimeClock;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RemoteConfigLoggedInBridgeComponent$$ExternalSyntheticLambda0 implements ElapsedRealtimeClock {
    @Override // com.amazon.rabbit.remoteconfig.ElapsedRealtimeClock
    public final long nowMs() {
        return SystemClock.elapsedRealtime();
    }
}
