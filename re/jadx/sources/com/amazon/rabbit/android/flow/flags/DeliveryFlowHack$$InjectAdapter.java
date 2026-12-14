package com.amazon.rabbit.android.flow.flags;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DeliveryFlowHack$$InjectAdapter extends Binding<DeliveryFlowHack> implements Provider<DeliveryFlowHack> {
    private Binding<Context> context;

    public DeliveryFlowHack$$InjectAdapter() {
        super("com.amazon.rabbit.android.flow.flags.DeliveryFlowHack", "members/com.amazon.rabbit.android.flow.flags.DeliveryFlowHack", true, DeliveryFlowHack.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DeliveryFlowHack.class, DeliveryFlowHack$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliveryFlowHack get() {
        return new DeliveryFlowHack(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
