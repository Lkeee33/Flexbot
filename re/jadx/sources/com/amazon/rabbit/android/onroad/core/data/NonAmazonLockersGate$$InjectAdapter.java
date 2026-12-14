package com.amazon.rabbit.android.onroad.core.data;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class NonAmazonLockersGate$$InjectAdapter extends Binding<NonAmazonLockersGate> implements Provider<NonAmazonLockersGate> {
    private Binding<WeblabManager> weblabManager;

    public NonAmazonLockersGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.data.NonAmazonLockersGate", "members/com.amazon.rabbit.android.onroad.core.data.NonAmazonLockersGate", false, NonAmazonLockersGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", NonAmazonLockersGate.class, NonAmazonLockersGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NonAmazonLockersGate get() {
        return new NonAmazonLockersGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
