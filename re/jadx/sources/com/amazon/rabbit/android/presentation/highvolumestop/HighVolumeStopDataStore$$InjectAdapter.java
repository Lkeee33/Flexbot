package com.amazon.rabbit.android.presentation.highvolumestop;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class HighVolumeStopDataStore$$InjectAdapter extends Binding<HighVolumeStopDataStore> implements Provider<HighVolumeStopDataStore> {
    private Binding<Context> context;

    public HighVolumeStopDataStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.highvolumestop.HighVolumeStopDataStore", "members/com.amazon.rabbit.android.presentation.highvolumestop.HighVolumeStopDataStore", false, HighVolumeStopDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", HighVolumeStopDataStore.class, HighVolumeStopDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HighVolumeStopDataStore get() {
        return new HighVolumeStopDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
