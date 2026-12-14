package com.amazon.rabbit.android.dagger;

import com.amazon.rabbit.android.business.navigation.NavigationEventManager;
import dagger.internal.BindingsGroup;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class NavigationModule$$ModuleAdapter extends ModuleAdapter<NavigationModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    /* JADX INFO: compiled from: NavigationModule$$ModuleAdapter.java */
    public static final class ProvideNavigationEventManagerProvidesAdapter extends ProvidesBinding<NavigationEventManager> implements Provider<NavigationEventManager> {
        private final NavigationModule module;

        public ProvideNavigationEventManagerProvidesAdapter(NavigationModule navigationModule) {
            super("com.amazon.rabbit.android.business.navigation.NavigationEventManager", true, "com.amazon.rabbit.android.dagger.NavigationModule", "provideNavigationEventManager");
            this.module = navigationModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public NavigationEventManager get() {
            return this.module.provideNavigationEventManager();
        }
    }

    public NavigationModule$$ModuleAdapter() {
        super(NavigationModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, NavigationModule navigationModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.business.navigation.NavigationEventManager", new ProvideNavigationEventManagerProvidesAdapter(navigationModule));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public NavigationModule newModule() {
        return new NavigationModule();
    }
}
