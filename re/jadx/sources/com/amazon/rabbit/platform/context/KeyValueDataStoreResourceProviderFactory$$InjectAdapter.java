package com.amazon.rabbit.platform.context;

import com.amazon.rabbit.platform.io.PlatformEncryptionProvider;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class KeyValueDataStoreResourceProviderFactory$$InjectAdapter extends Binding<KeyValueDataStoreResourceProviderFactory> implements Provider<KeyValueDataStoreResourceProviderFactory>, MembersInjector<KeyValueDataStoreResourceProviderFactory> {
    private Binding<PlatformEncryptionProvider> encryptionProvider;

    public KeyValueDataStoreResourceProviderFactory$$InjectAdapter() {
        super("com.amazon.rabbit.platform.context.KeyValueDataStoreResourceProviderFactory", "members/com.amazon.rabbit.platform.context.KeyValueDataStoreResourceProviderFactory", false, KeyValueDataStoreResourceProviderFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.encryptionProvider = linker.requestBinding("com.amazon.rabbit.platform.io.PlatformEncryptionProvider", KeyValueDataStoreResourceProviderFactory.class, KeyValueDataStoreResourceProviderFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public KeyValueDataStoreResourceProviderFactory get() {
        KeyValueDataStoreResourceProviderFactory keyValueDataStoreResourceProviderFactory = new KeyValueDataStoreResourceProviderFactory();
        injectMembers(keyValueDataStoreResourceProviderFactory);
        return keyValueDataStoreResourceProviderFactory;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.encryptionProvider);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(KeyValueDataStoreResourceProviderFactory keyValueDataStoreResourceProviderFactory) {
        keyValueDataStoreResourceProviderFactory.encryptionProvider = this.encryptionProvider.get();
    }
}
