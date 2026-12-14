package i;

import aws.sdk.kotlin.runtime.auth.credentials.SsoCredentialsProvider;
import aws.smithy.kotlin.runtime.http.operation.OperationHandler;
import com.amazon.eva.core.interfaces.eventTypes.AtStopBackguardNotification;
import com.amazon.geospatial.itinerary.model.Address;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.rabbit.android.business.pickup.PickupPreRequisiteControllerImpl;
import com.amazon.rabbit.dvic.kmp.contract.WorkflowType;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.MapConsumerV2;
import com.amplifyframework.predictions.aws.models.liveness.LivenessResponseStream;
import kotlin.jvm.functions.Function0;
import r.C3687a1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class t0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ t0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return t0.a();
            case 1:
                return SsoCredentialsProvider.resolve$lambda$2();
            case 2:
                return OperationHandler.call$lambda$5();
            case 3:
                return AtStopBackguardNotification._childSerializers$_anonymous_$0();
            case 4:
                return Address._childSerializers$_anonymous_$4();
            case 5:
                return MajixPlatformModule.metricManager_delegate$lambda$0();
            case 6:
                return PickupPreRequisiteControllerImpl.GroceryWorkflowPreRequisites.executePickupRequisites$lambda$2();
            case 7:
                return WorkflowType._init_$_anonymous_();
            case 8:
                return String0_commonMainKt.new_summary_page_inspection_results_delegate$lambda$0();
            case 9:
                return MapConsumerV2.drawTrip$lambda$0();
            case 10:
                return LivenessResponseStream._init_$_anonymous_();
            default:
                return C3687a1.a();
        }
    }
}
