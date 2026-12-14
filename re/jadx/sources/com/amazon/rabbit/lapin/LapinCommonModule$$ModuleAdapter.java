package com.amazon.rabbit.lapin;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes8.dex */
public final class LapinCommonModule$$ModuleAdapter extends ModuleAdapter<LapinCommonModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.lapin.messagebus.LapinMessageBusReceiveTaskHandlerBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public LapinCommonModule$$ModuleAdapter() {
        super(LapinCommonModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public LapinCommonModule newModule() {
        return new LapinCommonModule();
    }
}
