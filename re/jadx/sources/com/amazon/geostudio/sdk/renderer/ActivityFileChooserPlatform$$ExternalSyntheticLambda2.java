package com.amazon.geostudio.sdk.renderer;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ActivityFileChooserPlatform$$ExternalSyntheticLambda2 implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return ActivityFileChooserPlatform.cleanupExecutor$lambda$0(runnable);
    }
}
