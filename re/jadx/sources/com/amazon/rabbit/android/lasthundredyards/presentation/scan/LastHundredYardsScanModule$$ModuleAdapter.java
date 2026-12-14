package com.amazon.rabbit.android.lasthundredyards.presentation.scan;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes7.dex */
public final class LastHundredYardsScanModule$$ModuleAdapter extends ModuleAdapter<LastHundredYardsScanModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.lasthundredyards.presentation.scan.taskhandler.LastHundredYardsScanTaskHandlerBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public LastHundredYardsScanModule$$ModuleAdapter() {
        super(LastHundredYardsScanModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public LastHundredYardsScanModule newModule() {
        return new LastHundredYardsScanModule();
    }
}
