package com.amazon.rabbit.android.business.inactivity;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class InactivityManagerImpl$$ExternalSyntheticLambda0 implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return InactivityManagerImpl.lambda$new$0(runnable);
    }
}
