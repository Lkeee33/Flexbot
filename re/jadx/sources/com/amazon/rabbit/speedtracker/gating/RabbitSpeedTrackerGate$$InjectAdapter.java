package com.amazon.rabbit.speedtracker.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class RabbitSpeedTrackerGate$$InjectAdapter extends Binding<RabbitSpeedTrackerGate> implements Provider<RabbitSpeedTrackerGate> {
    private Binding<WeblabManager> weblabManager;

    public RabbitSpeedTrackerGate$$InjectAdapter() {
        super("com.amazon.rabbit.speedtracker.gating.RabbitSpeedTrackerGate", "members/com.amazon.rabbit.speedtracker.gating.RabbitSpeedTrackerGate", false, RabbitSpeedTrackerGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", RabbitSpeedTrackerGate.class, RabbitSpeedTrackerGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitSpeedTrackerGate get() {
        return new RabbitSpeedTrackerGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
