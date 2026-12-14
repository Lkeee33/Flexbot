package e;

import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneUTurnNotification;
import com.amazon.lastmile.routepause.models.RoutePauseItineraryActionEventType;
import com.amazon.mobile.attestation.AttestationManagerKt;
import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.android.lasthundredyards.substopselection.SubstopSelectionRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.visualnav.internal.ui.NavigationNotificationV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class I$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ I$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return I.c();
            case 1:
                return AtStopNetradyneUTurnNotification._childSerializers$_anonymous_$0();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return RoutePauseItineraryActionEventType._init_$_anonymous_();
            case 4:
                return Boolean.valueOf(AttestationManagerKt.AttestationManager$lambda$1());
            case 5:
                return InjectRabbitAppComponent._get_logger_$lambda$0$0();
            case 6:
                return GroceryRouteAutoAssignRequirement.callbackToCompletion$lambda$0();
            case 7:
                return SubstopSelectionRouter.onAttach$lambda$4();
            case 8:
                return String1_commonMainKt.reinspect_offline_delegate$lambda$0();
            default:
                return NavigationNotificationV2.registerReceiver$lambda$0();
        }
    }
}
