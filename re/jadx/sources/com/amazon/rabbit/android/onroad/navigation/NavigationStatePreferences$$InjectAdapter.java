package com.amazon.rabbit.android.onroad.navigation;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class NavigationStatePreferences$$InjectAdapter extends Binding<NavigationStatePreferences> implements Provider<NavigationStatePreferences> {
    private Binding<Context> context;

    public NavigationStatePreferences$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.navigation.NavigationStatePreferences", "members/com.amazon.rabbit.android.onroad.navigation.NavigationStatePreferences", true, NavigationStatePreferences.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", NavigationStatePreferences.class, NavigationStatePreferences$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NavigationStatePreferences get() {
        return new NavigationStatePreferences(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
