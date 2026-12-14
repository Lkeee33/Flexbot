package com.amazon.rabbit.android.onroad.presentation.gotolocation.spotlight;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class NavigationSpotlightGuidanceStore$$InjectAdapter extends Binding<NavigationSpotlightGuidanceStore> implements Provider<NavigationSpotlightGuidanceStore> {
    private Binding<Context> context;

    public NavigationSpotlightGuidanceStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.presentation.gotolocation.spotlight.NavigationSpotlightGuidanceStore", "members/com.amazon.rabbit.android.onroad.presentation.gotolocation.spotlight.NavigationSpotlightGuidanceStore", false, NavigationSpotlightGuidanceStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", NavigationSpotlightGuidanceStore.class, NavigationSpotlightGuidanceStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NavigationSpotlightGuidanceStore get() {
        return new NavigationSpotlightGuidanceStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
