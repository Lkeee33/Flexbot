package com.amazon.rabbit.android.presentation.wayfinding.scan.shim;

import com.amazon.rabbit.android.scanner.ScannerViewFactory;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class ScannerShimBuilder$$InjectAdapter extends Binding<ScannerShimBuilder> implements Provider<ScannerShimBuilder> {
    private Binding<ScannerViewFactory> scannerViewFactory;

    public ScannerShimBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.wayfinding.scan.shim.ScannerShimBuilder", "members/com.amazon.rabbit.android.presentation.wayfinding.scan.shim.ScannerShimBuilder", false, ScannerShimBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.scannerViewFactory = linker.requestBinding("com.amazon.rabbit.android.scanner.ScannerViewFactory", ScannerShimBuilder.class, ScannerShimBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ScannerShimBuilder get() {
        return new ScannerShimBuilder(this.scannerViewFactory.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.scannerViewFactory);
    }
}
