package com.amazon.rabbit.returns.business.revy.adolselection.refresh;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ADOLLocationsCache$$InjectAdapter extends Binding<ADOLLocationsCache> implements Provider<ADOLLocationsCache> {
    private Binding<RefreshClock> clock;

    public ADOLLocationsCache$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.revy.adolselection.refresh.ADOLLocationsCache", "members/com.amazon.rabbit.returns.business.revy.adolselection.refresh.ADOLLocationsCache", true, ADOLLocationsCache.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.clock = linker.requestBinding("com.amazon.rabbit.returns.business.revy.adolselection.refresh.RefreshClock", ADOLLocationsCache.class, ADOLLocationsCache$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ADOLLocationsCache get() {
        return new ADOLLocationsCache(this.clock.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.clock);
    }
}
