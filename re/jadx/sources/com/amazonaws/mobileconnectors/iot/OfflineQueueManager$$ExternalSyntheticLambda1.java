package com.amazonaws.mobileconnectors.iot;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class OfflineQueueManager$$ExternalSyntheticLambda1 implements OfflineQueueManager.HandlerFactory {
    @Override // com.amazonaws.mobileconnectors.iot.OfflineQueueManager.HandlerFactory
    public final Handler create(Looper looper) {
        return new Handler(looper);
    }
}
