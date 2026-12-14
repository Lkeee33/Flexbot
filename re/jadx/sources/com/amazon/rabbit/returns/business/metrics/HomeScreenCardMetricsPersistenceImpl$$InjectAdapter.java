package com.amazon.rabbit.returns.business.metrics;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class HomeScreenCardMetricsPersistenceImpl$$InjectAdapter extends Binding<HomeScreenCardMetricsPersistenceImpl> implements Provider<HomeScreenCardMetricsPersistenceImpl> {
    private Binding<Context> context;

    public HomeScreenCardMetricsPersistenceImpl$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.metrics.HomeScreenCardMetricsPersistenceImpl", "members/com.amazon.rabbit.returns.business.metrics.HomeScreenCardMetricsPersistenceImpl", true, HomeScreenCardMetricsPersistenceImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", HomeScreenCardMetricsPersistenceImpl.class, HomeScreenCardMetricsPersistenceImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HomeScreenCardMetricsPersistenceImpl get() {
        return new HomeScreenCardMetricsPersistenceImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
