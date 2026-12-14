package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class AMXLSdsUnificationGate$$InjectAdapter extends Binding<AMXLSdsUnificationGate> implements Provider<AMXLSdsUnificationGate> {
    private Binding<WeblabManager> weblabManager;

    public AMXLSdsUnificationGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.AMXLSdsUnificationGate", "members/com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.AMXLSdsUnificationGate", false, AMXLSdsUnificationGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", AMXLSdsUnificationGate.class, AMXLSdsUnificationGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AMXLSdsUnificationGate get() {
        return new AMXLSdsUnificationGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
