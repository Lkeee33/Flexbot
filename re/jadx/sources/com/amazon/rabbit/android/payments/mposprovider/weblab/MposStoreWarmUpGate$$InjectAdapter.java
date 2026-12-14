package com.amazon.rabbit.android.payments.mposprovider.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class MposStoreWarmUpGate$$InjectAdapter extends Binding<MposStoreWarmUpGate> implements Provider<MposStoreWarmUpGate> {
    private Binding<WeblabManager> weblabManager;

    public MposStoreWarmUpGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.mposprovider.weblab.MposStoreWarmUpGate", "members/com.amazon.rabbit.android.payments.mposprovider.weblab.MposStoreWarmUpGate", true, MposStoreWarmUpGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", MposStoreWarmUpGate.class, MposStoreWarmUpGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MposStoreWarmUpGate get() {
        return new MposStoreWarmUpGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
