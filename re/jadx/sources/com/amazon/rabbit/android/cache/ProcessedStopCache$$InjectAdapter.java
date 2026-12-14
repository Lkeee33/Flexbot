package com.amazon.rabbit.android.cache;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class ProcessedStopCache$$InjectAdapter extends Binding<ProcessedStopCache> implements Provider<ProcessedStopCache> {
    public ProcessedStopCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.cache.ProcessedStopCache", "members/com.amazon.rabbit.android.cache.ProcessedStopCache", true, ProcessedStopCache.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ProcessedStopCache get() {
        return new ProcessedStopCache();
    }
}
