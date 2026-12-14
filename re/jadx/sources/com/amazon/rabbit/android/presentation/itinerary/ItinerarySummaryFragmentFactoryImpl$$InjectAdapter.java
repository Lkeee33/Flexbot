package com.amazon.rabbit.android.presentation.itinerary;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ItinerarySummaryFragmentFactoryImpl$$InjectAdapter extends Binding<ItinerarySummaryFragmentFactoryImpl> implements Provider<ItinerarySummaryFragmentFactoryImpl> {
    public ItinerarySummaryFragmentFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.itinerary.ItinerarySummaryFragmentFactoryImpl", "members/com.amazon.rabbit.android.presentation.itinerary.ItinerarySummaryFragmentFactoryImpl", false, ItinerarySummaryFragmentFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ItinerarySummaryFragmentFactoryImpl get() {
        return new ItinerarySummaryFragmentFactoryImpl();
    }
}
