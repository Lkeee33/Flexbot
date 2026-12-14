package com.amazon.accesspointdxcore.dagger.modules;

import android.content.Context;
import com.amazon.accesspointdx.common.interfaces.WeblabProvider;
import com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor;
import com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider;
import com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider;
import dagger.internal.BindingsGroup;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class AccessPointDXCoreConfigModule$$ModuleAdapter extends ModuleAdapter<AccessPointDXCoreConfigModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    /* JADX INFO: compiled from: AccessPointDXCoreConfigModule$$ModuleAdapter.java */
    public static final class ProvideApplicationContextProvidesAdapter extends ProvidesBinding<Context> implements Provider<Context> {
        private final AccessPointDXCoreConfigModule module;

        public ProvideApplicationContextProvidesAdapter(AccessPointDXCoreConfigModule accessPointDXCoreConfigModule) {
            super("android.content.Context", true, "com.amazon.accesspointdxcore.dagger.modules.AccessPointDXCoreConfigModule", "provideApplicationContext");
            this.module = accessPointDXCoreConfigModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public Context get() {
            return this.module.provideApplicationContext();
        }
    }

    /* JADX INFO: compiled from: AccessPointDXCoreConfigModule$$ModuleAdapter.java */
    public static final class ProvideDatabaseAccessorProvidesAdapter extends ProvidesBinding<DatabaseAccessor> implements Provider<DatabaseAccessor> {
        private final AccessPointDXCoreConfigModule module;

        public ProvideDatabaseAccessorProvidesAdapter(AccessPointDXCoreConfigModule accessPointDXCoreConfigModule) {
            super("com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor", true, "com.amazon.accesspointdxcore.dagger.modules.AccessPointDXCoreConfigModule", "provideDatabaseAccessor");
            this.module = accessPointDXCoreConfigModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public DatabaseAccessor get() {
            return this.module.provideDatabaseAccessor();
        }
    }

    /* JADX INFO: compiled from: AccessPointDXCoreConfigModule$$ModuleAdapter.java */
    public static final class ProvideLoggingProviderProvidesAdapter extends ProvidesBinding<LoggingProvider> implements Provider<LoggingProvider> {
        private final AccessPointDXCoreConfigModule module;

        public ProvideLoggingProviderProvidesAdapter(AccessPointDXCoreConfigModule accessPointDXCoreConfigModule) {
            super("com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider", true, "com.amazon.accesspointdxcore.dagger.modules.AccessPointDXCoreConfigModule", "provideLoggingProvider");
            this.module = accessPointDXCoreConfigModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public LoggingProvider get() {
            return this.module.provideLoggingProvider();
        }
    }

    /* JADX INFO: compiled from: AccessPointDXCoreConfigModule$$ModuleAdapter.java */
    public static final class ProvideMetricsProviderProvidesAdapter extends ProvidesBinding<MetricsProvider> implements Provider<MetricsProvider> {
        private final AccessPointDXCoreConfigModule module;

        public ProvideMetricsProviderProvidesAdapter(AccessPointDXCoreConfigModule accessPointDXCoreConfigModule) {
            super("com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider", true, "com.amazon.accesspointdxcore.dagger.modules.AccessPointDXCoreConfigModule", "provideMetricsProvider");
            this.module = accessPointDXCoreConfigModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public MetricsProvider get() {
            return this.module.provideMetricsProvider();
        }
    }

    /* JADX INFO: compiled from: AccessPointDXCoreConfigModule$$ModuleAdapter.java */
    public static final class ProvideWeblabProviderProvidesAdapter extends ProvidesBinding<WeblabProvider> implements Provider<WeblabProvider> {
        private final AccessPointDXCoreConfigModule module;

        public ProvideWeblabProviderProvidesAdapter(AccessPointDXCoreConfigModule accessPointDXCoreConfigModule) {
            super("com.amazon.accesspointdx.common.interfaces.WeblabProvider", true, "com.amazon.accesspointdxcore.dagger.modules.AccessPointDXCoreConfigModule", "provideWeblabProvider");
            this.module = accessPointDXCoreConfigModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public WeblabProvider get() {
            return this.module.provideWeblabProvider();
        }
    }

    public AccessPointDXCoreConfigModule$$ModuleAdapter() {
        super(AccessPointDXCoreConfigModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, true, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, AccessPointDXCoreConfigModule accessPointDXCoreConfigModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor", new ProvideDatabaseAccessorProvidesAdapter(accessPointDXCoreConfigModule));
        bindingsGroup.contributeProvidesBinding("com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider", new ProvideLoggingProviderProvidesAdapter(accessPointDXCoreConfigModule));
        bindingsGroup.contributeProvidesBinding("com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider", new ProvideMetricsProviderProvidesAdapter(accessPointDXCoreConfigModule));
        bindingsGroup.contributeProvidesBinding("com.amazon.accesspointdx.common.interfaces.WeblabProvider", new ProvideWeblabProviderProvidesAdapter(accessPointDXCoreConfigModule));
        bindingsGroup.contributeProvidesBinding("android.content.Context", new ProvideApplicationContextProvidesAdapter(accessPointDXCoreConfigModule));
    }
}
