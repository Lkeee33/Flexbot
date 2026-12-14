package b;

import com.amazon.lastmile.itinerary.models.ItemStateWorkflowConstructData;
import com.amazon.lastmile.itinerary.models.RouteInjectionLatestUpdate;
import com.amazon.location.mock.LocationSystemStatusManager;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertmanager.SafetyEventAlertManager;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.widgets.homescreen.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.managers.AmbiguousDestinationManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class N$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ N$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return N.b();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return ItemStateWorkflowConstructData._childSerializers$_anonymous_();
            case 3:
                return RouteInjectionLatestUpdate._childSerializers$_anonymous_();
            case 4:
                return LocationSystemStatusManager.checkAndNotifyExpiration$lambda$0();
            case 5:
                return Unit.INSTANCE;
            case 6:
                return SafetyEventAlertManager.EVENT_TOPIC_MAP_delegate$lambda$0();
            case 7:
                return Long.valueOf(System.currentTimeMillis());
            case 8:
                return Drawable0_commonMainKt.ic_dvcr_driver_side_three_wheeler_delegate$lambda$0();
            case 9:
                return String0_commonMainKt.earnings_delegate$lambda$0();
            case 10:
                return AmbiguousDestinationManager.drawAmbiguousRouteDestination$lambda$1();
            default:
                return g.F.a();
        }
    }
}
