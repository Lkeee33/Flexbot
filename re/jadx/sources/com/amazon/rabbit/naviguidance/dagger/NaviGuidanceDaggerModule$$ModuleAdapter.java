package com.amazon.rabbit.naviguidance.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes16.dex */
public final class NaviGuidanceDaggerModule$$ModuleAdapter extends ModuleAdapter<NaviGuidanceDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.naviguidance.NaviGuidanceStateMachineDataSync", "members/com.amazon.rabbit.naviguidance.util.NaviGuidanceDataSyncUtil", "members/com.amazon.rabbit.naviguidance.guidance.UnableToDeliverGuidanceInputCreatorTask", "members/com.amazon.rabbit.naviguidance.guidance.GetStopArrivalGuidanceInputCreatorTask"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public NaviGuidanceDaggerModule$$ModuleAdapter() {
        super(NaviGuidanceDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public NaviGuidanceDaggerModule newModule() {
        return new NaviGuidanceDaggerModule();
    }
}
