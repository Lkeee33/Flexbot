package com.amazon.rabbit.incidentreport.di;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes15.dex */
public final class DangerAlertModule$$ModuleAdapter extends ModuleAdapter<DangerAlertModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public DangerAlertModule$$ModuleAdapter() {
        super(DangerAlertModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public DangerAlertModule newModule() {
        return new DangerAlertModule();
    }
}
