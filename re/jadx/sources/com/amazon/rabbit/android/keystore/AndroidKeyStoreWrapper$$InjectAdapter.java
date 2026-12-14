package com.amazon.rabbit.android.keystore;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AndroidKeyStoreWrapper$$InjectAdapter extends Binding<AndroidKeyStoreWrapper> implements Provider<AndroidKeyStoreWrapper> {
    private Binding<IRabbitEventClient> eventClient;
    private Binding<SecretKeyProvider> secretKeyProvider;

    public AndroidKeyStoreWrapper$$InjectAdapter() {
        super("com.amazon.rabbit.android.keystore.AndroidKeyStoreWrapper", "members/com.amazon.rabbit.android.keystore.AndroidKeyStoreWrapper", true, AndroidKeyStoreWrapper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.secretKeyProvider = linker.requestBinding("com.amazon.rabbit.android.keystore.SecretKeyProvider", AndroidKeyStoreWrapper.class, AndroidKeyStoreWrapper$$InjectAdapter.class.getClassLoader());
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", AndroidKeyStoreWrapper.class, AndroidKeyStoreWrapper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AndroidKeyStoreWrapper get() {
        return new AndroidKeyStoreWrapper(this.secretKeyProvider.get(), this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.secretKeyProvider);
        set.add(this.eventClient);
    }
}
