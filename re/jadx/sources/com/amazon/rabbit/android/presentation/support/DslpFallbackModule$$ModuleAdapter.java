package com.amazon.rabbit.android.presentation.support;

import com.amazon.rabbit.android.business.weblabs.WeblabId;
import dagger.internal.BindingsGroup;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import dagger.internal.SetBinding;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class DslpFallbackModule$$ModuleAdapter extends ModuleAdapter<DslpFallbackModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    /* JADX INFO: compiled from: DslpFallbackModule$$ModuleAdapter.java */
    public static final class ProvidesDslpFallbackWeblabsProvidesAdapter extends ProvidesBinding<Set<WeblabId>> implements Provider<Set<WeblabId>> {
        private final DslpFallbackModule module;

        public ProvidesDslpFallbackWeblabsProvidesAdapter(DslpFallbackModule dslpFallbackModule) {
            super("java.util.Set<com.amazon.rabbit.android.business.weblabs.WeblabId>", false, "com.amazon.rabbit.android.presentation.support.DslpFallbackModule", "providesDslpFallbackWeblabs");
            this.module = dslpFallbackModule;
            setLibrary(true);
        }

        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public Set<WeblabId> get() {
            return this.module.providesDslpFallbackWeblabs();
        }
    }

    public DslpFallbackModule$$ModuleAdapter() {
        super(DslpFallbackModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, DslpFallbackModule dslpFallbackModule) {
        SetBinding.add(bindingsGroup, "java.util.Set<com.amazon.rabbit.android.business.weblabs.WeblabId>", new ProvidesDslpFallbackWeblabsProvidesAdapter(dslpFallbackModule));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public DslpFallbackModule newModule() {
        return new DslpFallbackModule();
    }
}
