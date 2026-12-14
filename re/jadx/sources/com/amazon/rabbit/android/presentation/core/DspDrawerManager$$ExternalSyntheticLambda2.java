package com.amazon.rabbit.android.presentation.core;

import com.amazon.rabbit.android.executors.RabbitExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DspDrawerManager$$ExternalSyntheticLambda2 implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        RabbitExecutors.execute(runnable);
    }
}
