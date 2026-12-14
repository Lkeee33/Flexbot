package com.amazon.rabbit.android.presentation.itinerary;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ItineraryPreviewManagerImpl$$InjectAdapter extends Binding<ItineraryPreviewManagerImpl> implements Provider<ItineraryPreviewManagerImpl> {
    private Binding<Context> context;

    public ItineraryPreviewManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.itinerary.ItineraryPreviewManagerImpl", "members/com.amazon.rabbit.android.presentation.itinerary.ItineraryPreviewManagerImpl", false, ItineraryPreviewManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ItineraryPreviewManagerImpl.class, ItineraryPreviewManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ItineraryPreviewManagerImpl get() {
        return new ItineraryPreviewManagerImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
