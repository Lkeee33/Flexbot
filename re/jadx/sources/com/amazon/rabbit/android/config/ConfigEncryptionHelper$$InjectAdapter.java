package com.amazon.rabbit.android.config;

import com.amazon.rabbit.platform.io.PlatformEncryptionProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ConfigEncryptionHelper$$InjectAdapter extends Binding<ConfigEncryptionHelper> implements Provider<ConfigEncryptionHelper> {
    private Binding<PlatformEncryptionProvider> encryptionProvider;

    public ConfigEncryptionHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.config.ConfigEncryptionHelper", "members/com.amazon.rabbit.android.config.ConfigEncryptionHelper", false, ConfigEncryptionHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.encryptionProvider = linker.requestBinding("com.amazon.rabbit.platform.io.PlatformEncryptionProvider", ConfigEncryptionHelper.class, ConfigEncryptionHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ConfigEncryptionHelper get() {
        return new ConfigEncryptionHelper(this.encryptionProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.encryptionProvider);
    }
}
