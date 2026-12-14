package com.amazon.rabbit.android.lasthundredyards.presentation.manualgrouping;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes7.dex */
public final class ManualGroupingModule$$ModuleAdapter extends ModuleAdapter<ManualGroupingModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.lasthundredyards.presentation.manualgrouping.taskhandler.ManualGroupingTaskHandlerBuilder", "members/com.amazon.rabbit.android.lasthundredyards.presentation.manualgrouping.taskhandler.sendedititineraryrequest.SendEditItineraryRequestTaskHandlerBuilder", "members/com.amazon.rabbit.android.lasthundredyards.presentation.manualgrouping.taskhandler.reconcileedititineraryresponse.ReconcileEditItineraryResponseTaskHandlerBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public ManualGroupingModule$$ModuleAdapter() {
        super(ManualGroupingModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public ManualGroupingModule newModule() {
        return new ManualGroupingModule();
    }
}
