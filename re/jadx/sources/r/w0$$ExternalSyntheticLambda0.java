package r;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneSeatbeltComplianceNotification;
import com.amazon.geospatial.itinerary.model.StopNavigationContext;
import com.amazon.lastmile.incidentreport.models.SubmitDriverSafetyIncidentV1Request;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class w0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ w0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return EnumsKt.createSimpleEnumSerializer("com.iloq.sdk.plus.internal.network.response.PermissionValue", EnumC3731w0.values());
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassActivityStackAttributesValid$lambda$60());
            case 2:
                return AtStopNetradyneSeatbeltComplianceNotification._childSerializers$_anonymous_$0();
            case 3:
                return StopNavigationContext._childSerializers$_anonymous_();
            case 4:
                return SubmitDriverSafetyIncidentV1Request._childSerializers$_anonymous_$0();
            case 5:
                return GroceryRouteAutoAssignRequirement.mustFetchAwfRequirement$lambda$1();
            default:
                return String0_commonMainKt.pre_trip_inspection_navi_message_delegate$lambda$0();
        }
    }
}
