package defpackage;

import com.amazon.android.dagger.application.ContextModule;
import com.amazon.rabbit.pickup.nodemetadatasowinfo.NodeMetadataSoWInfoBuilder;
import com.amazon.rabbit.pickup.pickupsummary.PickupSummaryBuilder;
import com.amazon.rabbit.pickup.routeexception.BottomSheetBuilder;
import com.amazon.rabbit.pickup.routeoverview.RouteOverviewBuilder;
import com.amazon.rabbit.pickup.routescaninstructions.RouteScanInstructionsBuilder;
import dagger.Module;

/* JADX INFO: loaded from: classes.dex */
@Module(complete = false, includes = {ContextModule.class}, injects = {PickupSummaryBuilder.class, BottomSheetBuilder.class, RouteScanInstructionsBuilder.class, NodeMetadataSoWInfoBuilder.class, RouteOverviewBuilder.class})
public class AppModule {
}
