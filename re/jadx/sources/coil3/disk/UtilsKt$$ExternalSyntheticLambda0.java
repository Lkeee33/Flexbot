package coil3.disk;

import com.amazon.lastmile.mobile.workflow.resources.ActualResourceCollectorsKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.groceryrouteassignment.gating.GroceryRouteAssignmentGatingManagerImpl;
import com.amazon.rabbit.routeassignment.presentation.routereadywithcart.AutoAssignRouteReadyWithCartInteractor;
import com.amazon.visualnav.internal.ui.managers.ParkingLayerManager;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class UtilsKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ UtilsKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return UtilsKt.instance_delegate$lambda$0();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return ActualResourceCollectorsKt.allDrawableResources_delegate$lambda$0();
            case 3:
                return Unit.INSTANCE;
            case 4:
                return String0_commonMainKt.AVI_finish_all_work_and_park_delegate$lambda$0();
            case 5:
                return GroceryRouteAssignmentGatingManagerImpl.isAutoAssignForGroceryEnabled$lambda$1();
            case 6:
                return AutoAssignRouteReadyWithCartInteractor.onEvent$lambda$0();
            case 7:
                return ParkingLayerManager.clearParkingLayer$lambda$0();
            default:
                return AmplifyOutputsDataImpl.Storage._childSerializers$_anonymous_();
        }
    }
}
