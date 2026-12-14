package com.amazon.rabbit.android.polaroid.gate;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PhotoMetricsDownloadGate$$InjectAdapter extends Binding<PhotoMetricsDownloadGate> implements Provider<PhotoMetricsDownloadGate> {
    private Binding<WeblabManager> weblabManager;

    public PhotoMetricsDownloadGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.polaroid.gate.PhotoMetricsDownloadGate", "members/com.amazon.rabbit.android.polaroid.gate.PhotoMetricsDownloadGate", false, PhotoMetricsDownloadGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", PhotoMetricsDownloadGate.class, PhotoMetricsDownloadGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PhotoMetricsDownloadGate get() {
        return new PhotoMetricsDownloadGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
