package r;

import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneSignViolationNotification;
import com.amazon.geospatial.itinerary.model.Substop;
import com.amazon.lastmile.incidentreport.models.SubmitDriverSafetyIncidentV1Request;
import com.amazon.lastmile.routepause.models.RoutePauseEnforcement;
import com.amazon.rabbit.activityhub.standingsV3.recordkeeping.RequestRecordStatusProvider;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class z0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ z0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return r1.Companion.serializer();
            case 1:
                return AtStopNetradyneSignViolationNotification._childSerializers$_anonymous_$0();
            case 2:
                return Substop._childSerializers$_anonymous_();
            case 3:
                return SubmitDriverSafetyIncidentV1Request._childSerializers$_anonymous_$2();
            case 4:
                return RoutePauseEnforcement._childSerializers$_anonymous_();
            case 5:
                return RequestRecordStatusProvider._currentStatusFlow_delegate$lambda$0();
            case 6:
                return GroceryRouteAutoAssignRequirement.mustBeginRouteAssignmentFlow$lambda$0();
            case 7:
                return Unit.INSTANCE;
            default:
                return String0_commonMainKt.rabbit_app_name_delegate$lambda$0();
        }
    }
}
