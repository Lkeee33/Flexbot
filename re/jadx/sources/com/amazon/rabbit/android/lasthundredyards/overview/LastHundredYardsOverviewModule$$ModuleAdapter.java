package com.amazon.rabbit.android.lasthundredyards.overview;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes7.dex */
public final class LastHundredYardsOverviewModule$$ModuleAdapter extends ModuleAdapter<LastHundredYardsOverviewModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.FetchOverviewStopBundlesTask", "members/com.amazon.rabbit.android.lasthundredyards.business.disposition.taskhandlers.GetOperationAttributeTask"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public LastHundredYardsOverviewModule$$ModuleAdapter() {
        super(LastHundredYardsOverviewModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public LastHundredYardsOverviewModule newModule() {
        return new LastHundredYardsOverviewModule();
    }
}
