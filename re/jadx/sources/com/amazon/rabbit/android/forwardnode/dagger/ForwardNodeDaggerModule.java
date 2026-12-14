package com.amazon.rabbit.android.forwardnode.dagger;

import com.amazon.rabbit.android.forwardnode.business.demultiplex.DemultiplexBagLevelFulfillmentsTask;
import com.amazon.rabbit.android.forwardnode.data.fulfillment.LoadFulfillmentDataProvider;
import com.amazon.rabbit.android.forwardnode.data.fulfillment.SaveFulfillmentDataProvider;
import com.amazon.rabbit.android.forwardnode.data.statemachine.synchronizer.WalkerRoutePickupStateMachineDataSynchronizer;
import com.amazon.rabbit.android.forwardnode.presentation.pickupsummary.PickupSummaryBuilder;
import com.amazon.rabbit.android.forwardnode.presentation.routeassignment.FetchRouteAssignmentBuilder;
import com.amazon.rabbit.android.forwardnode.presentation.routedispatch.DispatchRoutesBuilder;
import com.amazon.rabbit.android.forwardnode.presentation.scanroute.ScanRouteQRCodeBuilder;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: ForwardNodeDaggerModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/dagger/ForwardNodeDaggerModule;", "", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {FetchRouteAssignmentBuilder.class, DispatchRoutesBuilder.class, ScanRouteQRCodeBuilder.class, PickupSummaryBuilder.class, WalkerRoutePickupStateMachineDataSynchronizer.class, DemultiplexBagLevelFulfillmentsTask.class, LoadFulfillmentDataProvider.class, SaveFulfillmentDataProvider.class}, library = true)
public final class ForwardNodeDaggerModule {
}
