package com.amazonaws.mobileconnectors.iot;

import android.os.HandlerThread;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class OfflineQueueManager$$ExternalSyntheticLambda0 implements OfflineQueueManager.HandlerThreadFactory {
    @Override // com.amazonaws.mobileconnectors.iot.OfflineQueueManager.HandlerThreadFactory
    public final HandlerThread create(String str) {
        return new HandlerThread(str);
    }
}
