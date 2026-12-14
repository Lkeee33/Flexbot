package com.amazon.rabbit.android.dagger;

import com.amazon.flex.scheduling.lux.FlexSchedulingBackendIdentifiers;
import dagger.internal.BindingsGroup;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LuxConfigurationModule$$ModuleAdapter extends ModuleAdapter<LuxConfigurationModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    /* JADX INFO: compiled from: LuxConfigurationModule$$ModuleAdapter.java */
    public static final class ProvidesFSLuxIdentifiersProvidesAdapter extends ProvidesBinding<FlexSchedulingBackendIdentifiers> implements Provider<FlexSchedulingBackendIdentifiers> {
        private final LuxConfigurationModule module;

        public ProvidesFSLuxIdentifiersProvidesAdapter(LuxConfigurationModule luxConfigurationModule) {
            super("com.amazon.flex.scheduling.lux.FlexSchedulingBackendIdentifiers", true, "com.amazon.rabbit.android.dagger.LuxConfigurationModule", "providesFSLuxIdentifiers");
            this.module = luxConfigurationModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public FlexSchedulingBackendIdentifiers get() {
            return this.module.providesFSLuxIdentifiers();
        }
    }

    public LuxConfigurationModule$$ModuleAdapter() {
        super(LuxConfigurationModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, LuxConfigurationModule luxConfigurationModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.flex.scheduling.lux.FlexSchedulingBackendIdentifiers", new ProvidesFSLuxIdentifiersProvidesAdapter(luxConfigurationModule));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public LuxConfigurationModule newModule() {
        return new LuxConfigurationModule();
    }
}
