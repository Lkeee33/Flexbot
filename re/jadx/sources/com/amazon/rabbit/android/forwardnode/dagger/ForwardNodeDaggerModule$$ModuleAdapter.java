package com.amazon.rabbit.android.forwardnode.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes5.dex */
public final class ForwardNodeDaggerModule$$ModuleAdapter extends ModuleAdapter<ForwardNodeDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.forwardnode.presentation.routeassignment.FetchRouteAssignmentBuilder", "members/com.amazon.rabbit.android.forwardnode.presentation.routedispatch.DispatchRoutesBuilder", "members/com.amazon.rabbit.android.forwardnode.presentation.scanroute.ScanRouteQRCodeBuilder", "members/com.amazon.rabbit.android.forwardnode.presentation.pickupsummary.PickupSummaryBuilder", "members/com.amazon.rabbit.android.forwardnode.data.statemachine.synchronizer.WalkerRoutePickupStateMachineDataSynchronizer", "members/com.amazon.rabbit.android.forwardnode.business.demultiplex.DemultiplexBagLevelFulfillmentsTask", "members/com.amazon.rabbit.android.forwardnode.data.fulfillment.LoadFulfillmentDataProvider", "members/com.amazon.rabbit.android.forwardnode.data.fulfillment.SaveFulfillmentDataProvider"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public ForwardNodeDaggerModule$$ModuleAdapter() {
        super(ForwardNodeDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public ForwardNodeDaggerModule newModule() {
        return new ForwardNodeDaggerModule();
    }
}
