package com.amazon.rabbit.android.data.config;

import com.amazon.rabbit.android.shared.data.config.DefaultConfigManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ThirdPartyLockerProviderConfigImpl$$InjectAdapter extends Binding<ThirdPartyLockerProviderConfigImpl> implements Provider<ThirdPartyLockerProviderConfigImpl> {
    private Binding<DefaultConfigManager> defaultConfigManager;

    public ThirdPartyLockerProviderConfigImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.config.ThirdPartyLockerProviderConfigImpl", "members/com.amazon.rabbit.android.data.config.ThirdPartyLockerProviderConfigImpl", true, ThirdPartyLockerProviderConfigImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.defaultConfigManager = linker.requestBinding("com.amazon.rabbit.android.shared.data.config.DefaultConfigManager", ThirdPartyLockerProviderConfigImpl.class, ThirdPartyLockerProviderConfigImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ThirdPartyLockerProviderConfigImpl get() {
        return new ThirdPartyLockerProviderConfigImpl(this.defaultConfigManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.defaultConfigManager);
    }
}
