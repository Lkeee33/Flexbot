package com.amazon.rabbitmessagebroker;

import android.os.HandlerThread;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class HandlerFacade$$ExternalSyntheticLambda1 implements HandlerFacade.HandlerThreadFactory {
    @Override // com.amazon.rabbitmessagebroker.HandlerFacade.HandlerThreadFactory
    public final HandlerThread create(String str) {
        return new HandlerThread(str);
    }
}
