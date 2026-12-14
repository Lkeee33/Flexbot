package com.amazon.rabbit.android.onroad.util;

import com.amazon.rabbit.android.business.forwardnode.MMOTGate;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class HubDeliveryUtil$$InjectAdapter extends Binding<HubDeliveryUtil> implements Provider<HubDeliveryUtil> {
    private Binding<MMOTGate> mmotGate;

    public HubDeliveryUtil$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.util.HubDeliveryUtil", "members/com.amazon.rabbit.android.onroad.util.HubDeliveryUtil", false, HubDeliveryUtil.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mmotGate = linker.requestBinding("com.amazon.rabbit.android.business.forwardnode.MMOTGate", HubDeliveryUtil.class, HubDeliveryUtil$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HubDeliveryUtil get() {
        return new HubDeliveryUtil(this.mmotGate.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mmotGate);
    }
}
