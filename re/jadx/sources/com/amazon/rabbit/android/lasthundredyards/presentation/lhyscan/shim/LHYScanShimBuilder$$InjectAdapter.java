package com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.shim;

import com.amazon.rabbit.android.scanner.ScannerViewFactory;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class LHYScanShimBuilder$$InjectAdapter extends Binding<LHYScanShimBuilder> implements Provider<LHYScanShimBuilder> {
    private Binding<ScannerViewFactory> scannerViewFactory;

    public LHYScanShimBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.shim.LHYScanShimBuilder", "members/com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.shim.LHYScanShimBuilder", false, LHYScanShimBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.scannerViewFactory = linker.requestBinding("com.amazon.rabbit.android.scanner.ScannerViewFactory", LHYScanShimBuilder.class, LHYScanShimBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LHYScanShimBuilder get() {
        return new LHYScanShimBuilder(this.scannerViewFactory.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.scannerViewFactory);
    }
}
