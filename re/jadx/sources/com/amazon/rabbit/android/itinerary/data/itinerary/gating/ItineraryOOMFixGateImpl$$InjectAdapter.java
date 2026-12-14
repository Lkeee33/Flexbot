package com.amazon.rabbit.android.itinerary.data.itinerary.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ItineraryOOMFixGateImpl$$InjectAdapter extends Binding<ItineraryOOMFixGateImpl> implements Provider<ItineraryOOMFixGateImpl> {
    private Binding<WeblabManager> weblabManager;

    public ItineraryOOMFixGateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.itinerary.data.itinerary.gating.ItineraryOOMFixGateImpl", "members/com.amazon.rabbit.android.itinerary.data.itinerary.gating.ItineraryOOMFixGateImpl", false, ItineraryOOMFixGateImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", ItineraryOOMFixGateImpl.class, ItineraryOOMFixGateImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ItineraryOOMFixGateImpl get() {
        return new ItineraryOOMFixGateImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
