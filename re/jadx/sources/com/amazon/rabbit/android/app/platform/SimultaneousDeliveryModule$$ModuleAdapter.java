package com.amazon.rabbit.android.app.platform;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes27.dex */
public final class SimultaneousDeliveryModule$$ModuleAdapter extends ModuleAdapter<SimultaneousDeliveryModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.onroad.core.stops.grouping.HelpingHandGroupingGate", "members/com.amazon.rabbit.android.onroad.core.stops.grouping.RiskAwareDeliveryGate"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public SimultaneousDeliveryModule$$ModuleAdapter() {
        super(SimultaneousDeliveryModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public SimultaneousDeliveryModule newModule() {
        return new SimultaneousDeliveryModule();
    }
}
