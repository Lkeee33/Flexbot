package com.amazon.rabbit.android.updater.model;

import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class DownloadItemConfigProvider$$InjectAdapter extends Binding<DownloadItemConfigProvider> implements Provider<DownloadItemConfigProvider> {
    private Binding<RabbitBuildProperties> rabbitBuildProperties;

    public DownloadItemConfigProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.updater.model.DownloadItemConfigProvider", "members/com.amazon.rabbit.android.updater.model.DownloadItemConfigProvider", true, DownloadItemConfigProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.rabbitBuildProperties = linker.requestBinding("com.amazon.rabbit.platform.properties.RabbitBuildProperties", DownloadItemConfigProvider.class, DownloadItemConfigProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DownloadItemConfigProvider get() {
        return new DownloadItemConfigProvider(this.rabbitBuildProperties.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.rabbitBuildProperties);
    }
}
