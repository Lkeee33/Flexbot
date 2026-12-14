package com.amazon.rabbit.android.bunny.commandexecutors;

import com.amazon.rabbit.android.bunny.VaprExitScanManager;
import dagger.internal.Binding;
import dagger.internal.BindingsGroup;
import dagger.internal.Linker;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import dagger.internal.SetBinding;
import java.util.Set;

/* JADX INFO: loaded from: classes28.dex */
public final class DefaultCommandHandlersModule$$ModuleAdapter extends ModuleAdapter<DefaultCommandHandlersModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public DefaultCommandHandlersModule$$ModuleAdapter() {
        super(DefaultCommandHandlersModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, final DefaultCommandHandlersModule defaultCommandHandlersModule) {
        SetBinding.add(bindingsGroup, "java.util.Set<com.amazon.rabbit.android.bunny.commandexecutors.BunnyDefaultCommandHandler>", new ProvidesBinding<Set<BunnyDefaultCommandHandler>>(defaultCommandHandlersModule) { // from class: com.amazon.rabbit.android.bunny.commandexecutors.DefaultCommandHandlersModule$$ModuleAdapter$ProvideDefaultCommandHandlers$RabbitBunnyIntegration_Android_releaseProvidesAdapter
            private Binding<AuthorizeCBLCommandHandler> authorizeCBLCommandExecutor;
            private Binding<BreakCommandHandler> breakCommandHandler;
            private final DefaultCommandHandlersModule module;
            private Binding<VaprExitScanManager> vaprExitScanManager;

            {
                super("java.util.Set<com.amazon.rabbit.android.bunny.commandexecutors.BunnyDefaultCommandHandler>", false, "com.amazon.rabbit.android.bunny.commandexecutors.DefaultCommandHandlersModule", "provideDefaultCommandHandlers$RabbitBunnyIntegration_Android_release");
                this.module = defaultCommandHandlersModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.authorizeCBLCommandExecutor = linker.requestBinding("com.amazon.rabbit.android.bunny.commandexecutors.AuthorizeCBLCommandHandler", DefaultCommandHandlersModule.class, DefaultCommandHandlersModule$$ModuleAdapter$ProvideDefaultCommandHandlers$RabbitBunnyIntegration_Android_releaseProvidesAdapter.class.getClassLoader());
                this.breakCommandHandler = linker.requestBinding("com.amazon.rabbit.android.bunny.commandexecutors.BreakCommandHandler", DefaultCommandHandlersModule.class, DefaultCommandHandlersModule$$ModuleAdapter$ProvideDefaultCommandHandlers$RabbitBunnyIntegration_Android_releaseProvidesAdapter.class.getClassLoader());
                this.vaprExitScanManager = linker.requestBinding("com.amazon.rabbit.android.bunny.VaprExitScanManager", DefaultCommandHandlersModule.class, DefaultCommandHandlersModule$$ModuleAdapter$ProvideDefaultCommandHandlers$RabbitBunnyIntegration_Android_releaseProvidesAdapter.class.getClassLoader());
            }

            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public Set<BunnyDefaultCommandHandler> get() {
                return this.module.provideDefaultCommandHandlers$RabbitBunnyIntegration_Android_release(this.authorizeCBLCommandExecutor.get(), this.breakCommandHandler.get(), this.vaprExitScanManager.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.authorizeCBLCommandExecutor);
                set.add(this.breakCommandHandler);
                set.add(this.vaprExitScanManager);
            }
        });
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public DefaultCommandHandlersModule newModule() {
        return new DefaultCommandHandlersModule();
    }
}
