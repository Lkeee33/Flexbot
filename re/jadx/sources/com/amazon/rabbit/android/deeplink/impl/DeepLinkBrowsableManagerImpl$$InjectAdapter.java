package com.amazon.rabbit.android.deeplink.impl;

import com.amazon.rabbit.android.shared.browsable.BrowsableManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class DeepLinkBrowsableManagerImpl$$InjectAdapter extends Binding<DeepLinkBrowsableManagerImpl> implements Provider<DeepLinkBrowsableManagerImpl> {
    private Binding<BrowsableManager> browsableManager;

    public DeepLinkBrowsableManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.deeplink.impl.DeepLinkBrowsableManagerImpl", "members/com.amazon.rabbit.android.deeplink.impl.DeepLinkBrowsableManagerImpl", false, DeepLinkBrowsableManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.browsableManager = linker.requestBinding("@javax.inject.Named(value=DeepLinkingBrowsableManager)/com.amazon.rabbit.android.shared.browsable.BrowsableManager", DeepLinkBrowsableManagerImpl.class, DeepLinkBrowsableManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeepLinkBrowsableManagerImpl get() {
        return new DeepLinkBrowsableManagerImpl(this.browsableManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.browsableManager);
    }
}
