package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import com.amazon.rabbit.android.data.deg.ItinerarySyncManager;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ParallelLoadingItineraryRefreshBroadcastReceiver$$InjectAdapter extends Binding<ParallelLoadingItineraryRefreshBroadcastReceiver> implements Provider<ParallelLoadingItineraryRefreshBroadcastReceiver>, MembersInjector<ParallelLoadingItineraryRefreshBroadcastReceiver> {
    private Binding<ItinerarySyncManager> itinerarySyncManager;

    public ParallelLoadingItineraryRefreshBroadcastReceiver$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.pickup.loadingguidance.ParallelLoadingItineraryRefreshBroadcastReceiver", "members/com.amazon.rabbit.android.presentation.pickup.loadingguidance.ParallelLoadingItineraryRefreshBroadcastReceiver", true, ParallelLoadingItineraryRefreshBroadcastReceiver.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.itinerarySyncManager = linker.requestBinding("com.amazon.rabbit.android.data.deg.ItinerarySyncManager", ParallelLoadingItineraryRefreshBroadcastReceiver.class, ParallelLoadingItineraryRefreshBroadcastReceiver$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ParallelLoadingItineraryRefreshBroadcastReceiver get() {
        ParallelLoadingItineraryRefreshBroadcastReceiver parallelLoadingItineraryRefreshBroadcastReceiver = new ParallelLoadingItineraryRefreshBroadcastReceiver();
        injectMembers(parallelLoadingItineraryRefreshBroadcastReceiver);
        return parallelLoadingItineraryRefreshBroadcastReceiver;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.itinerarySyncManager);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(ParallelLoadingItineraryRefreshBroadcastReceiver parallelLoadingItineraryRefreshBroadcastReceiver) {
        parallelLoadingItineraryRefreshBroadcastReceiver.itinerarySyncManager = this.itinerarySyncManager.get();
    }
}
