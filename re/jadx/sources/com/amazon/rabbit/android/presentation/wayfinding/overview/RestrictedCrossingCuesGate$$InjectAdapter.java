package com.amazon.rabbit.android.presentation.wayfinding.overview;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class RestrictedCrossingCuesGate$$InjectAdapter extends Binding<RestrictedCrossingCuesGate> implements Provider<RestrictedCrossingCuesGate> {
    private Binding<WeblabManager> weblabManager;

    public RestrictedCrossingCuesGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.wayfinding.overview.RestrictedCrossingCuesGate", "members/com.amazon.rabbit.android.presentation.wayfinding.overview.RestrictedCrossingCuesGate", false, RestrictedCrossingCuesGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", RestrictedCrossingCuesGate.class, RestrictedCrossingCuesGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RestrictedCrossingCuesGate get() {
        return new RestrictedCrossingCuesGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
