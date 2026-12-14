package com.amazon.rabbit.widgets.homescreen;

import com.amazon.lastmile.itinerary.models.RouteTransparencyWorkflowConstruct;
import com.amazon.location.mock.LocationSystemStatusManager;
import com.amazon.rabbit.dvic.kmp.impl.resources.Plurals0_commonMainKt;
import com.amazon.visualnav.internal.ui.managers.AmbiguousDestinationManagerV3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class String0_commonMainKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ String0_commonMainKt$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return String0_commonMainKt.profile_delegate$lambda$0();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return RouteTransparencyWorkflowConstruct._childSerializers$_anonymous_();
            case 3:
                return LocationSystemStatusManager.SimpleGnssStatusMonitor.onStarted$lambda$0();
            case 4:
                return Plurals0_commonMainKt.AVI_vehicle_inspection_new_summary_page_issues_mixed_delegate$lambda$0();
            default:
                return AmbiguousDestinationManagerV3.drawAmbiguousRouteDestination$lambda$0();
        }
    }
}
