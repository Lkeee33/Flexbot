package com.amazon.flex.scheduling.vegas.presentation.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes24.dex */
public final class VegasPresentationDaggerModule$$ModuleAdapter extends ModuleAdapter<VegasPresentationDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.flex.scheduling.vegas.presentation.viewentries.FilterHeaderRowViewEntry"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public VegasPresentationDaggerModule$$ModuleAdapter() {
        super(VegasPresentationDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public VegasPresentationDaggerModule newModule() {
        return new VegasPresentationDaggerModule();
    }
}
