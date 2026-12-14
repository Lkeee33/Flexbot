package com.amazon.rabbit.android.lasthundredyards.presentation.manualentry;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes7.dex */
public final class ManualEntryModule$$ModuleAdapter extends ModuleAdapter<ManualEntryModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.lasthundredyards.presentation.manualentry.taskhandler.ManualEntryTaskHandlerBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public ManualEntryModule$$ModuleAdapter() {
        super(ManualEntryModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public ManualEntryModule newModule() {
        return new ManualEntryModule();
    }
}
