package androidx.compose.material3;

import android.os.SystemClock;
import com.amazon.geo.mapsv2.util.AmazonMapsModule;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.itinerary.models.ForwardNodeInfoWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.OtherDeliveryInstructionType;
import com.amazon.maps.engagement.viewmodel.ContextualFeedbackViewModel;
import com.amazon.rabbit.android.itinerary.brics.ItineraryMapRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class NavigationRailKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NavigationRailKt$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return DefaultNavigationRailOverride.INSTANCE;
            case 1:
                return AmazonMapsModule.context_delegate$lambda$0();
            case 2:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_loggedInScopedInstances_$lambda$21$0$1();
            case 3:
                return ForwardNodeInfoWorkflowConstruct._childSerializers$_anonymous_();
            case 4:
                return OtherDeliveryInstructionType._init_$_anonymous_();
            case 5:
                return ContextualFeedbackViewModel.registerNavigationStrategies$lambda$0$4();
            case 6:
                return ItineraryMapRouter.handleAttachDetailDrawer$lambda$1();
            case 7:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 8:
                return Unit.INSTANCE;
            case 9:
                return Drawable0_commonMainKt.ic_dvcr_passenger_side_two_wheeler_delegate$lambda$0();
            case 10:
                return String1_commonMainKt.take_photo_issue_delegate$lambda$0();
            case 11:
                return Unit.INSTANCE;
            case 12:
                return NavigationViewV2.subscribeViews$lambda$0$0();
            default:
                return Unit.INSTANCE;
        }
    }
}
