package u;

import aws.smithy.kotlin.runtime.awsprotocol.ClockSkewInterceptor;
import com.amazon.lastmile.itinerary.models.TransferDispatchWorkflowConstructData;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.models.InspectionType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class g$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ g$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return g.a();
            case 1:
                return ClockSkewInterceptor.modifyBeforeAttemptCompletion_gIAlu_s$lambda$4$lambda$2();
            case 2:
                return TransferDispatchWorkflowConstructData.DispatchRoute._childSerializers$_anonymous_$0();
            case 3:
                return String0_commonMainKt.AVI_modal_add_your_issues_main_delegate$lambda$0();
            default:
                return InspectionType._init_$_anonymous_();
        }
    }
}
