package defpackage;

import com.amazon.android.dagger.application.ContextModule;
import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class AppModule$$ModuleAdapter extends ModuleAdapter<AppModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.pickup.pickupsummary.PickupSummaryBuilder", "members/com.amazon.rabbit.pickup.routeexception.BottomSheetBuilder", "members/com.amazon.rabbit.pickup.routescaninstructions.RouteScanInstructionsBuilder", "members/com.amazon.rabbit.pickup.nodemetadatasowinfo.NodeMetadataSoWInfoBuilder", "members/com.amazon.rabbit.pickup.routeoverview.RouteOverviewBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = {ContextModule.class};

    public AppModule$$ModuleAdapter() {
        super(AppModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, false);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public AppModule newModule() {
        return new AppModule();
    }
}
