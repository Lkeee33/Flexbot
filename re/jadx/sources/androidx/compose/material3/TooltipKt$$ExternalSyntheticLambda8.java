package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.LivenessSessionResult;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.LivenessTaskFragment;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TooltipKt$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return TooltipKt.layoutCaret_J5j9r9c$lambda$22$lambda$21((Placeable) obj2, (Placeable.PlacementScope) obj);
            case 1:
                return LivenessTaskFragment.handleNavigation$lambda$1((LivenessTaskFragment) obj2, (LivenessSessionResult) obj);
            default:
                return StopExecutionWorkflowV6Enhanced.LaunchFulfillmentStateMachine.after$lambda$0(obj2, obj);
        }
    }
}
