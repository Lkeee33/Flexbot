package com.amazon.rabbit.android.taskhandlers;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes11.dex */
public final class GuidanceTaskHandlersDaggerModule$$ModuleAdapter extends ModuleAdapter<GuidanceTaskHandlersDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.taskhandlers.itineraryoverview.createitineraryoverview.CreateItineraryOverviewBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public GuidanceTaskHandlersDaggerModule$$ModuleAdapter() {
        super(GuidanceTaskHandlersDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public GuidanceTaskHandlersDaggerModule newModule() {
        return new GuidanceTaskHandlersDaggerModule();
    }
}
