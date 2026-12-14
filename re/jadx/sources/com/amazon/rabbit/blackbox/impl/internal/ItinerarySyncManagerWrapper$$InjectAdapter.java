package com.amazon.rabbit.blackbox.impl.internal;

import com.amazon.rabbit.android.data.deg.ItinerarySyncManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class ItinerarySyncManagerWrapper$$InjectAdapter extends Binding<ItinerarySyncManagerWrapper> implements Provider<ItinerarySyncManagerWrapper> {
    private Binding<ItinerarySyncManager> itinerarySyncManager;

    public ItinerarySyncManagerWrapper$$InjectAdapter() {
        super("com.amazon.rabbit.blackbox.impl.internal.ItinerarySyncManagerWrapper", "members/com.amazon.rabbit.blackbox.impl.internal.ItinerarySyncManagerWrapper", false, ItinerarySyncManagerWrapper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.itinerarySyncManager = linker.requestBinding("com.amazon.rabbit.android.data.deg.ItinerarySyncManager", ItinerarySyncManagerWrapper.class, ItinerarySyncManagerWrapper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ItinerarySyncManagerWrapper get() {
        return new ItinerarySyncManagerWrapper(this.itinerarySyncManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.itinerarySyncManager);
    }
}
