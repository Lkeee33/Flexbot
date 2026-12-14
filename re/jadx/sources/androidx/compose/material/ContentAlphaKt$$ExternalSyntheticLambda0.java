package androidx.compose.material;

import androidx.window.area.WindowAreaController;
import com.amazon.lastmile.mobile.workflow.resources.ActualResourceCollectorsKt;
import com.amazon.maps.visual.BitmapDescriptorFactory;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.android.scanner.bric.scanqrcode.ScanQRCodeInteractor;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.groceryrouteassignment.gating.GroceryRouteAssignmentGatingManagerImpl;
import com.amazon.rabbit.routeassignment.presentation.routereadywithcart.AutoAssignRouteReadyWithCartInteractor;
import com.facebook.react.uimanager.events.KeyEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContentAlphaKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ContentAlphaKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(ContentAlphaKt.LocalContentAlpha$lambda$0());
            case 1:
                return WindowAreaController.windowAreaController_delegate$lambda$1();
            case 2:
                return ActualResourceCollectorsKt.allStringResources_delegate$lambda$0();
            case 3:
                return BitmapDescriptorFactory.factory_delegate$lambda$0();
            case 4:
                return AutoAssignWaitForRoutePreparedInteractor.routeIsReady$lambda$0();
            case 5:
                return ScanQRCodeInteractor.networkOfflineResult_delegate$lambda$0();
            case 6:
                return String0_commonMainKt.dvic_overview_navi_button_delegate$lambda$0();
            case 7:
                return GroceryRouteAssignmentGatingManagerImpl.isAutoAssignForGroceryEnabled$lambda$2();
            case 8:
                return AutoAssignRouteReadyWithCartInteractor.onEvent$lambda$1();
            case 9:
                return KeyEvent.CODE_MAP_delegate$lambda$0();
            default:
                return Unit.INSTANCE;
        }
    }
}
