package r;

import aws.smithy.kotlin.runtime.http.operation.OperationHandler;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneDriverDistractionNotification;
import com.amazon.geospatial.itinerary.model.Address;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.rabbit.android.business.pickup.PickupPreRequisiteControllerImpl;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class c$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ c$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3690c.a();
            case 1:
                return OperationHandler.call$lambda$6();
            case 2:
                return AtStopNetradyneDriverDistractionNotification._childSerializers$_anonymous_();
            case 3:
                return Address._childSerializers$_anonymous_$5();
            case 4:
                return MajixPlatformModule.volleyRequestQueue_delegate$lambda$0();
            case 5:
                return PickupPreRequisiteControllerImpl.GroceryWorkflowPreRequisites.executePickupRequisites$lambda$3();
            default:
                return String0_commonMainKt.paper_inspection_confirm_delegate$lambda$0();
        }
    }
}
