package com.amazon.rabbit.android.darkmode.lifecycle;

import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RabbitDarkModeLifecycleHandler$$InjectAdapter extends Binding<RabbitDarkModeLifecycleHandler> implements Provider<RabbitDarkModeLifecycleHandler>, MembersInjector<RabbitDarkModeLifecycleHandler> {
    private Binding<RabbitDarkModeManager> darkModeManager;

    public RabbitDarkModeLifecycleHandler$$InjectAdapter() {
        super("com.amazon.rabbit.android.darkmode.lifecycle.RabbitDarkModeLifecycleHandler", "members/com.amazon.rabbit.android.darkmode.lifecycle.RabbitDarkModeLifecycleHandler", true, RabbitDarkModeLifecycleHandler.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.darkModeManager = linker.requestBinding("com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager", RabbitDarkModeLifecycleHandler.class, RabbitDarkModeLifecycleHandler$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitDarkModeLifecycleHandler get() {
        RabbitDarkModeLifecycleHandler rabbitDarkModeLifecycleHandler = new RabbitDarkModeLifecycleHandler();
        injectMembers(rabbitDarkModeLifecycleHandler);
        return rabbitDarkModeLifecycleHandler;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.darkModeManager);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(RabbitDarkModeLifecycleHandler rabbitDarkModeLifecycleHandler) {
        rabbitDarkModeLifecycleHandler.darkModeManager = this.darkModeManager.get();
    }
}
