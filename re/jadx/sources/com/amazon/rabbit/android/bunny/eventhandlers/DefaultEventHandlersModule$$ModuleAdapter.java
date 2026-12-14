package com.amazon.rabbit.android.bunny.eventhandlers;

import dagger.internal.Binding;
import dagger.internal.BindingsGroup;
import dagger.internal.Linker;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import dagger.internal.SetBinding;
import java.util.Set;

/* JADX INFO: loaded from: classes28.dex */
public final class DefaultEventHandlersModule$$ModuleAdapter extends ModuleAdapter<DefaultEventHandlersModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public DefaultEventHandlersModule$$ModuleAdapter() {
        super(DefaultEventHandlersModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, final DefaultEventHandlersModule defaultEventHandlersModule) {
        SetBinding.add(bindingsGroup, "java.util.Set<com.amazon.rabbit.android.bunny.eventhandlers.BunnyDefaultEventHandler>", new ProvidesBinding<Set<BunnyDefaultEventHandler>>(defaultEventHandlersModule) { // from class: com.amazon.rabbit.android.bunny.eventhandlers.DefaultEventHandlersModule$$ModuleAdapter$ProvideDefaultEventHandlers$RabbitBunnyIntegration_Android_releaseProvidesAdapter
            private final DefaultEventHandlersModule module;
            private Binding<NavigationEventHandler> navigationEventHandler;

            {
                super("java.util.Set<com.amazon.rabbit.android.bunny.eventhandlers.BunnyDefaultEventHandler>", false, "com.amazon.rabbit.android.bunny.eventhandlers.DefaultEventHandlersModule", "provideDefaultEventHandlers$RabbitBunnyIntegration_Android_release");
                this.module = defaultEventHandlersModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.navigationEventHandler = linker.requestBinding("com.amazon.rabbit.android.bunny.eventhandlers.NavigationEventHandler", DefaultEventHandlersModule.class, DefaultEventHandlersModule$$ModuleAdapter$ProvideDefaultEventHandlers$RabbitBunnyIntegration_Android_releaseProvidesAdapter.class.getClassLoader());
            }

            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public Set<BunnyDefaultEventHandler> get() {
                return this.module.provideDefaultEventHandlers$RabbitBunnyIntegration_Android_release(this.navigationEventHandler.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.navigationEventHandler);
            }
        });
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public DefaultEventHandlersModule newModule() {
        return new DefaultEventHandlersModule();
    }
}
