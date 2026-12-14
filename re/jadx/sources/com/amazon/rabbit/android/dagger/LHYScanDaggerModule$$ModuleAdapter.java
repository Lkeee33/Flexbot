package com.amazon.rabbit.android.dagger;

import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.ScanStatusCheckerFactory;
import dagger.internal.BindingsGroup;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LHYScanDaggerModule$$ModuleAdapter extends ModuleAdapter<LHYScanDaggerModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    /* JADX INFO: compiled from: LHYScanDaggerModule$$ModuleAdapter.java */
    public static final class ProvideScanStatusCheckerFactoryProvidesAdapter extends ProvidesBinding<ScanStatusCheckerFactory> implements Provider<ScanStatusCheckerFactory> {
        private final LHYScanDaggerModule module;

        public ProvideScanStatusCheckerFactoryProvidesAdapter(LHYScanDaggerModule lHYScanDaggerModule) {
            super("com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.ScanStatusCheckerFactory", true, "com.amazon.rabbit.android.dagger.LHYScanDaggerModule", "provideScanStatusCheckerFactory");
            this.module = lHYScanDaggerModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public ScanStatusCheckerFactory get() {
            return this.module.provideScanStatusCheckerFactory();
        }
    }

    public LHYScanDaggerModule$$ModuleAdapter() {
        super(LHYScanDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, LHYScanDaggerModule lHYScanDaggerModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.ScanStatusCheckerFactory", new ProvideScanStatusCheckerFactoryProvidesAdapter(lHYScanDaggerModule));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public LHYScanDaggerModule newModule() {
        return new LHYScanDaggerModule();
    }
}
