package com.amazon.rabbit.android.securedelivery.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class SecureDeliveryGate$$InjectAdapter extends Binding<SecureDeliveryGate> implements Provider<SecureDeliveryGate> {
    private Binding<WeblabManager> weblabManager;

    public SecureDeliveryGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.securedelivery.gating.SecureDeliveryGate", "members/com.amazon.rabbit.android.securedelivery.gating.SecureDeliveryGate", false, SecureDeliveryGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", SecureDeliveryGate.class, SecureDeliveryGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureDeliveryGate get() {
        return new SecureDeliveryGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
