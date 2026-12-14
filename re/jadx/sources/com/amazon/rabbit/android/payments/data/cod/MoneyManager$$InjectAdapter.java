package com.amazon.rabbit.android.payments.data.cod;

import com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class MoneyManager$$InjectAdapter extends Binding<MoneyManager> implements Provider<MoneyManager> {
    private Binding<OnRoadConfigurationProvider> onRoadConfigurationProvider;

    public MoneyManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.data.cod.MoneyManager", "members/com.amazon.rabbit.android.payments.data.cod.MoneyManager", false, MoneyManager.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.onRoadConfigurationProvider = linker.requestBinding("com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider", MoneyManager.class, MoneyManager$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MoneyManager get() {
        return new MoneyManager(this.onRoadConfigurationProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.onRoadConfigurationProvider);
    }
}
