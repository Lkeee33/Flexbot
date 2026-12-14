package com.amazon.rabbitmessagebroker;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class HandlerFacade$$ExternalSyntheticLambda0 implements HandlerFacade.HandlerFactory {
    @Override // com.amazon.rabbitmessagebroker.HandlerFacade.HandlerFactory
    public final Handler create(Looper looper) {
        return new Handler(looper);
    }
}
