package com.amazon.rabbit.android.onroad.presentation.scanpackages;

import com.amazon.rabbit.android.accessinformation.api.oneclickexit.AccessOneClickExitTimerStore;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ScanPackagesAmazonAccessListener$$InjectAdapter extends Binding<ScanPackagesAmazonAccessListener> implements Provider<ScanPackagesAmazonAccessListener> {
    private Binding<AccessOneClickExitTimerStore> accessOneClickExitTimerStore;

    public ScanPackagesAmazonAccessListener$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.presentation.scanpackages.ScanPackagesAmazonAccessListener", "members/com.amazon.rabbit.android.onroad.presentation.scanpackages.ScanPackagesAmazonAccessListener", false, ScanPackagesAmazonAccessListener.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.accessOneClickExitTimerStore = linker.requestBinding("com.amazon.rabbit.android.accessinformation.api.oneclickexit.AccessOneClickExitTimerStore", ScanPackagesAmazonAccessListener.class, ScanPackagesAmazonAccessListener$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ScanPackagesAmazonAccessListener get() {
        return new ScanPackagesAmazonAccessListener(this.accessOneClickExitTimerStore.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.accessOneClickExitTimerStore);
    }
}
