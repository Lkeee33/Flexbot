package com.amazon.rabbit.android.guidance.carousel.bric.views;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ViewCarouselVideoLayout$$ExternalSyntheticLambda1 implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return ViewCarouselVideoLayout.releaseExecutor$lambda$0(runnable);
    }
}
