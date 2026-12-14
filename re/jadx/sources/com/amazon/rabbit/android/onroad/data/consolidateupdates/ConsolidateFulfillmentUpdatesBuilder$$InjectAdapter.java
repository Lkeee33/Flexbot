package com.amazon.rabbit.android.onroad.data.consolidateupdates;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ConsolidateFulfillmentUpdatesBuilder$$InjectAdapter extends Binding<ConsolidateFulfillmentUpdatesBuilder> implements Provider<ConsolidateFulfillmentUpdatesBuilder>, MembersInjector<ConsolidateFulfillmentUpdatesBuilder> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public ConsolidateFulfillmentUpdatesBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.data.consolidateupdates.ConsolidateFulfillmentUpdatesBuilder", "members/com.amazon.rabbit.android.onroad.data.consolidateupdates.ConsolidateFulfillmentUpdatesBuilder", false, ConsolidateFulfillmentUpdatesBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", ConsolidateFulfillmentUpdatesBuilder.class, ConsolidateFulfillmentUpdatesBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ConsolidateFulfillmentUpdatesBuilder get() {
        ConsolidateFulfillmentUpdatesBuilder consolidateFulfillmentUpdatesBuilder = new ConsolidateFulfillmentUpdatesBuilder();
        injectMembers(consolidateFulfillmentUpdatesBuilder);
        return consolidateFulfillmentUpdatesBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.mobileAnalyticsHelper);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(ConsolidateFulfillmentUpdatesBuilder consolidateFulfillmentUpdatesBuilder) {
        consolidateFulfillmentUpdatesBuilder.mobileAnalyticsHelper = this.mobileAnalyticsHelper.get();
    }
}
