package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class ReplenishmentsChecklistDataStore$$InjectAdapter extends Binding<ReplenishmentsChecklistDataStore> implements Provider<ReplenishmentsChecklistDataStore> {
    private Binding<Context> context;

    public ReplenishmentsChecklistDataStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist.ReplenishmentsChecklistDataStore", "members/com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist.ReplenishmentsChecklistDataStore", true, ReplenishmentsChecklistDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ReplenishmentsChecklistDataStore.class, ReplenishmentsChecklistDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReplenishmentsChecklistDataStore get() {
        return new ReplenishmentsChecklistDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
