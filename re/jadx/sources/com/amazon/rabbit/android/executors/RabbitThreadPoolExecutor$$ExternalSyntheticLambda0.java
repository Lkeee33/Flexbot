package com.amazon.rabbit.android.executors;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RabbitThreadPoolExecutor$$ExternalSyntheticLambda0 implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        RabbitThreadPoolExecutor.delegatingSerialExecutor$lambda$0(runnable);
    }
}
