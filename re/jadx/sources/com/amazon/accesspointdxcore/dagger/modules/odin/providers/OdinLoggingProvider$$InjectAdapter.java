package com.amazon.accesspointdxcore.dagger.modules.odin.providers;

import com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class OdinLoggingProvider$$InjectAdapter extends Binding<OdinLoggingProvider> implements Provider<OdinLoggingProvider> {
    private Binding<LoggingProvider> loggingProvider;

    public OdinLoggingProvider$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.dagger.modules.odin.providers.OdinLoggingProvider", "members/com.amazon.accesspointdxcore.dagger.modules.odin.providers.OdinLoggingProvider", true, OdinLoggingProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.loggingProvider = linker.requestBinding("com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider", OdinLoggingProvider.class, OdinLoggingProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public OdinLoggingProvider get() {
        return new OdinLoggingProvider(this.loggingProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.loggingProvider);
    }
}
