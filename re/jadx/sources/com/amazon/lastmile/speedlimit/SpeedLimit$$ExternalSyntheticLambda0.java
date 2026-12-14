package com.amazon.lastmile.speedlimit;

import com.amazon.geospatial.module.GeospatialModule;
import com.amazon.rabbit.activityhub.statemachine.ActivityHubStateMachineSynchronizer;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.compose.resources.ResourceReaderKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class SpeedLimit$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SpeedLimit$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SpeedLimit._childSerializers$_anonymous_();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return GeospatialModule.autoRegionUpdateManager_delegate$lambda$0();
            case 3:
                return ActivityHubStateMachineSynchronizer.loadStateMachineStream$lambda$1();
            case 4:
                return GoToLocationRouter.attachDetailDrawer$lambda$4();
            case 5:
                return String1_commonMainKt.vehicle_inspection_checklist_checking_an_issue_delegate$lambda$0();
            default:
                return ResourceReaderKt.DefaultResourceReader;
        }
    }
}
