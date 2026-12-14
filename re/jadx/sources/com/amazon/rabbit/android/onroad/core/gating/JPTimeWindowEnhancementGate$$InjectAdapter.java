package com.amazon.rabbit.android.onroad.core.gating;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class JPTimeWindowEnhancementGate$$InjectAdapter extends Binding<JPTimeWindowEnhancementGate> implements Provider<JPTimeWindowEnhancementGate> {
    private Binding<RemoteConfigFacade> remoteConfigFacade;

    public JPTimeWindowEnhancementGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.gating.JPTimeWindowEnhancementGate", "members/com.amazon.rabbit.android.onroad.core.gating.JPTimeWindowEnhancementGate", true, JPTimeWindowEnhancementGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.remoteConfigFacade = linker.requestBinding("com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade", JPTimeWindowEnhancementGate.class, JPTimeWindowEnhancementGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public JPTimeWindowEnhancementGate get() {
        return new JPTimeWindowEnhancementGate(this.remoteConfigFacade.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.remoteConfigFacade);
    }
}
