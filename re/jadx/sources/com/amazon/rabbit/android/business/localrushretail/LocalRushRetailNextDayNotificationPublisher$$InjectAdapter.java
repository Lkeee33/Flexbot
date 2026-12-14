package com.amazon.rabbit.android.business.localrushretail;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LocalRushRetailNextDayNotificationPublisher$$InjectAdapter extends Binding<LocalRushRetailNextDayNotificationPublisher> implements Provider<LocalRushRetailNextDayNotificationPublisher>, MembersInjector<LocalRushRetailNextDayNotificationPublisher> {
    private Binding<IRabbitEventClient> eventClient;

    public LocalRushRetailNextDayNotificationPublisher$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.localrushretail.LocalRushRetailNextDayNotificationPublisher", "members/com.amazon.rabbit.android.business.localrushretail.LocalRushRetailNextDayNotificationPublisher", false, LocalRushRetailNextDayNotificationPublisher.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", LocalRushRetailNextDayNotificationPublisher.class, LocalRushRetailNextDayNotificationPublisher$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalRushRetailNextDayNotificationPublisher get() {
        LocalRushRetailNextDayNotificationPublisher localRushRetailNextDayNotificationPublisher = new LocalRushRetailNextDayNotificationPublisher();
        injectMembers(localRushRetailNextDayNotificationPublisher);
        return localRushRetailNextDayNotificationPublisher;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.eventClient);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(LocalRushRetailNextDayNotificationPublisher localRushRetailNextDayNotificationPublisher) {
        localRushRetailNextDayNotificationPublisher.eventClient = this.eventClient.get();
    }
}
