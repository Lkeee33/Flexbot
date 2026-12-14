package com.amazon.rabbit.android.log.metrics.mobileanalytics;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class PersistedAmaData$$InjectAdapter extends Binding<PersistedAmaData> implements Provider<PersistedAmaData> {
    private Binding<Context> context;

    public PersistedAmaData$$InjectAdapter() {
        super("com.amazon.rabbit.android.log.metrics.mobileanalytics.PersistedAmaData", "members/com.amazon.rabbit.android.log.metrics.mobileanalytics.PersistedAmaData", true, PersistedAmaData.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", PersistedAmaData.class, PersistedAmaData$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PersistedAmaData get() {
        return new PersistedAmaData(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
