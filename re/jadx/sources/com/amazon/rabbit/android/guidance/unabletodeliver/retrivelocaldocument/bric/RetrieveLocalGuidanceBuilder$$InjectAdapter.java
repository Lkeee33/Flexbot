package com.amazon.rabbit.android.guidance.unabletodeliver.retrivelocaldocument.bric;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class RetrieveLocalGuidanceBuilder$$InjectAdapter extends Binding<RetrieveLocalGuidanceBuilder> implements Provider<RetrieveLocalGuidanceBuilder>, MembersInjector<RetrieveLocalGuidanceBuilder> {
    private Binding<Context> context;

    public RetrieveLocalGuidanceBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.guidance.unabletodeliver.retrivelocaldocument.bric.RetrieveLocalGuidanceBuilder", "members/com.amazon.rabbit.android.guidance.unabletodeliver.retrivelocaldocument.bric.RetrieveLocalGuidanceBuilder", false, RetrieveLocalGuidanceBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RetrieveLocalGuidanceBuilder.class, RetrieveLocalGuidanceBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RetrieveLocalGuidanceBuilder get() {
        RetrieveLocalGuidanceBuilder retrieveLocalGuidanceBuilder = new RetrieveLocalGuidanceBuilder();
        injectMembers(retrieveLocalGuidanceBuilder);
        return retrieveLocalGuidanceBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(RetrieveLocalGuidanceBuilder retrieveLocalGuidanceBuilder) {
        retrieveLocalGuidanceBuilder.context = this.context.get();
    }
}
