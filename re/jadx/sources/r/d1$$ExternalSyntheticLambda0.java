package r;

import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneFollowingDistanceNotification;
import com.amazon.geospatial.itinerary.model.AddressDetails;
import com.amazon.lastmile.incidentreport.models.IncidentType;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.rabbit.android.business.pickup.PickupPreRequisiteControllerImpl;
import com.amazon.rabbit.dvic.kmp.impl.business.photostore.GetPhotoUploadURLsResponse;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.lapin.stringservice.ParameterizedListString;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class d1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ d1$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return d1.a();
            case 1:
                return AtStopNetradyneFollowingDistanceNotification._childSerializers$_anonymous_();
            case 2:
                return AddressDetails._childSerializers$_anonymous_$0();
            case 3:
                return IncidentType._init_$_anonymous_();
            case 4:
                return MajixPlatformModule.configManager_delegate$lambda$0();
            case 5:
                return PickupPreRequisiteControllerImpl.GroceryWorkflowPreRequisites.executePickupRequisites$lambda$6();
            case 6:
                return GetPhotoUploadURLsResponse._childSerializers$_anonymous_$0();
            case 7:
                return String0_commonMainKt.paper_inspection_post_trip_delegate$lambda$0();
            default:
                return ParameterizedListString._childSerializers$_anonymous_();
        }
    }
}
