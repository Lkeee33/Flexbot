package com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan;

import android.content.Context;
import com.amazon.rabbit.android.onroad.core.lhyscan.LHYScanGate;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class LHYScanFtuxStore$$InjectAdapter extends Binding<LHYScanFtuxStore> implements Provider<LHYScanFtuxStore> {
    private Binding<Context> context;
    private Binding<LHYScanGate> lhyScanGate;

    public LHYScanFtuxStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanFtuxStore", "members/com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanFtuxStore", true, LHYScanFtuxStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LHYScanFtuxStore.class, LHYScanFtuxStore$$InjectAdapter.class.getClassLoader());
        this.lhyScanGate = linker.requestBinding("com.amazon.rabbit.android.onroad.core.lhyscan.LHYScanGate", LHYScanFtuxStore.class, LHYScanFtuxStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LHYScanFtuxStore get() {
        return new LHYScanFtuxStore(this.context.get(), this.lhyScanGate.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.lhyScanGate);
    }
}
