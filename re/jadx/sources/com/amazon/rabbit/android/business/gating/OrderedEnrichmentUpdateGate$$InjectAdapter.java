package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class OrderedEnrichmentUpdateGate$$InjectAdapter extends Binding<OrderedEnrichmentUpdateGate> implements Provider<OrderedEnrichmentUpdateGate> {
    private Binding<WeblabManager> weblabManager;

    public OrderedEnrichmentUpdateGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.gating.OrderedEnrichmentUpdateGate", "members/com.amazon.rabbit.android.business.gating.OrderedEnrichmentUpdateGate", true, OrderedEnrichmentUpdateGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", OrderedEnrichmentUpdateGate.class, OrderedEnrichmentUpdateGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public OrderedEnrichmentUpdateGate get() {
        return new OrderedEnrichmentUpdateGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
