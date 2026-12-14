package com.amazon.rabbit.android.keystore;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class SecretKeyProviderV23$$InjectAdapter extends Binding<SecretKeyProviderV23> implements Provider<SecretKeyProviderV23> {
    private Binding<IRabbitEventClient> eventClient;

    public SecretKeyProviderV23$$InjectAdapter() {
        super("com.amazon.rabbit.android.keystore.SecretKeyProviderV23", "members/com.amazon.rabbit.android.keystore.SecretKeyProviderV23", true, SecretKeyProviderV23.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", SecretKeyProviderV23.class, SecretKeyProviderV23$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecretKeyProviderV23 get() {
        return new SecretKeyProviderV23(this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eventClient);
    }
}
