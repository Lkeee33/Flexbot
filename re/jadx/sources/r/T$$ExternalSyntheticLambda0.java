package r;

import com.amazon.eva.core.interfaces.EVAFeatureConfiguration;
import com.amazon.geospatial.itinerary.model.Address;
import com.amazon.lastmile.incidentreport.models.GetIncidentPhotoUploadUrlsRequest;
import com.amazon.rabbit.android.business.pickup.PickupPreRequisiteControllerImpl;
import com.amazon.rabbit.dvic.kmp.contract.VsaGroundingResult;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amplifyframework.predictions.aws.models.liveness.FaceMovementAndLightServerChallenge;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class T$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ T$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return T.a();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return EVAFeatureConfiguration._childSerializers$_anonymous_();
            case 3:
                return Address._childSerializers$_anonymous_$1();
            case 4:
                return GetIncidentPhotoUploadUrlsRequest._childSerializers$_anonymous_();
            case 5:
                return PickupPreRequisiteControllerImpl.GroceryWorkflowPreRequisites.defaultToPickup$lambda$0();
            case 6:
                return VsaGroundingResult._childSerializers$_anonymous_();
            case 7:
                return String0_commonMainKt.AVI_modal_scanner_not_working_ok_btn_delegate$lambda$0();
            default:
                return FaceMovementAndLightServerChallenge._childSerializers$_anonymous_();
        }
    }
}
