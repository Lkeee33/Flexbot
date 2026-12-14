package com.amazon.rabbit.android.presentation.maps.feedback.contextual;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes9.dex */
public final class MapsEngagementDaggerModule$$ModuleAdapter extends ModuleAdapter<MapsEngagementDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.presentation.maps.feedback.contextual.MapsEngagementStateMachineDataSynchronizer"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public MapsEngagementDaggerModule$$ModuleAdapter() {
        super(MapsEngagementDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public MapsEngagementDaggerModule newModule() {
        return new MapsEngagementDaggerModule();
    }
}
