package androidx.compose.foundation.layout;

import android.content.Context;
import androidx.compose.ui.platform.InspectorInfo;
import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsButtonConfiguration;
import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsRouter;
import com.amazon.rabbit.android.business.scancompliance.CallStatusAdapter;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import com.amazon.rabbit.platform.demo.activity.StateMachineActivity;
import com.amazon.rabbit.platform.tasks.statemachine.StateMachineLaunchRequest;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OffsetKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OffsetKt$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return OffsetKt.absoluteOffset$lambda$0((Function1) obj2, (InspectorInfo) obj);
            case 1:
                return AssignmentDetailsRouter.onAttach$lambda$1((AssignmentDetailsButtonConfiguration) obj2, (Context) obj);
            case 2:
                return CallStatusAdapter.setValuesForSuccessfulPins$lambda$1((CallStatusAdapter) obj2, (Map.Entry) obj);
            case 3:
                return StopExecutionWorkflowV6Enhanced.EvaluateStopExecutionStatus.after$lambda$0(obj2, obj);
            default:
                return StateMachineActivity.startStateMachine$lambda$0((StateMachineActivity) obj2, "StateMachineActivity", (StateMachineLaunchRequest) obj);
        }
    }
}
