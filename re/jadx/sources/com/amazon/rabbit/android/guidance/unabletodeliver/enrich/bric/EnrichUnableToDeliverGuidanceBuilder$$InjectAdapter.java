package com.amazon.rabbit.android.guidance.unabletodeliver.enrich.bric;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class EnrichUnableToDeliverGuidanceBuilder$$InjectAdapter extends Binding<EnrichUnableToDeliverGuidanceBuilder> implements Provider<EnrichUnableToDeliverGuidanceBuilder>, MembersInjector<EnrichUnableToDeliverGuidanceBuilder> {
    private Binding<Context> context;

    public EnrichUnableToDeliverGuidanceBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.guidance.unabletodeliver.enrich.bric.EnrichUnableToDeliverGuidanceBuilder", "members/com.amazon.rabbit.android.guidance.unabletodeliver.enrich.bric.EnrichUnableToDeliverGuidanceBuilder", false, EnrichUnableToDeliverGuidanceBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", EnrichUnableToDeliverGuidanceBuilder.class, EnrichUnableToDeliverGuidanceBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EnrichUnableToDeliverGuidanceBuilder get() {
        EnrichUnableToDeliverGuidanceBuilder enrichUnableToDeliverGuidanceBuilder = new EnrichUnableToDeliverGuidanceBuilder();
        injectMembers(enrichUnableToDeliverGuidanceBuilder);
        return enrichUnableToDeliverGuidanceBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(EnrichUnableToDeliverGuidanceBuilder enrichUnableToDeliverGuidanceBuilder) {
        enrichUnableToDeliverGuidanceBuilder.context = this.context.get();
    }
}
