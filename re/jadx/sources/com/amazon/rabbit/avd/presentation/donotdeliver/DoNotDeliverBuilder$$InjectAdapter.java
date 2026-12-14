package com.amazon.rabbit.avd.presentation.donotdeliver;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class DoNotDeliverBuilder$$InjectAdapter extends Binding<DoNotDeliverBuilder> implements Provider<DoNotDeliverBuilder>, MembersInjector<DoNotDeliverBuilder> {
    private Binding<Context> context;

    public DoNotDeliverBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.avd.presentation.donotdeliver.DoNotDeliverBuilder", "members/com.amazon.rabbit.avd.presentation.donotdeliver.DoNotDeliverBuilder", false, DoNotDeliverBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DoNotDeliverBuilder.class, DoNotDeliverBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DoNotDeliverBuilder get() {
        DoNotDeliverBuilder doNotDeliverBuilder = new DoNotDeliverBuilder();
        injectMembers(doNotDeliverBuilder);
        return doNotDeliverBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(DoNotDeliverBuilder doNotDeliverBuilder) {
        doNotDeliverBuilder.context = this.context.get();
    }
}
