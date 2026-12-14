package com.amazon.rabbit.doorstepservices.business.buybacktoregular;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class BuyBackDriverGuidanceStore$$InjectAdapter extends Binding<BuyBackDriverGuidanceStore> implements Provider<BuyBackDriverGuidanceStore> {
    private Binding<Context> context;

    public BuyBackDriverGuidanceStore$$InjectAdapter() {
        super("com.amazon.rabbit.doorstepservices.business.buybacktoregular.BuyBackDriverGuidanceStore", "members/com.amazon.rabbit.doorstepservices.business.buybacktoregular.BuyBackDriverGuidanceStore", false, BuyBackDriverGuidanceStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", BuyBackDriverGuidanceStore.class, BuyBackDriverGuidanceStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BuyBackDriverGuidanceStore get() {
        return new BuyBackDriverGuidanceStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
