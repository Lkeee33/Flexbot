package com.amazon.rabbit.android.data.gateway;

import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class HeaderProviderImpl$$InjectAdapter extends Binding<HeaderProviderImpl> implements Provider<HeaderProviderImpl> {
    private Binding<RabbitBuildProperties> rabbitBuildProperties;

    public HeaderProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.HeaderProviderImpl", "members/com.amazon.rabbit.android.data.gateway.HeaderProviderImpl", false, HeaderProviderImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.rabbitBuildProperties = linker.requestBinding("com.amazon.rabbit.platform.properties.RabbitBuildProperties", HeaderProviderImpl.class, HeaderProviderImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HeaderProviderImpl get() {
        return new HeaderProviderImpl(this.rabbitBuildProperties.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.rabbitBuildProperties);
    }
}
