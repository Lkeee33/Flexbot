package androidx.lifecycle;

import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.rabbit.android.data.deg.RecordItineraryActionsMetricsHelper;
import com.amazon.rabbit.android.presentation.itinerary.LaunchStopExecutionStateMachineActivity;
import com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric.EarningsListFragment;
import com.amazon.rabbit.lmp.earnings.utils.OneTimeEvent;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Transformations$switchMap$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Transformations$switchMap$2$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return Transformations.AnonymousClass2.onChanged$lambda$0((MediatorLiveData) obj2, obj);
            case 1:
                return RecordItineraryActionsMetricsHelper.loadAllItineraryActions$lambda$0((RecordItineraryActionsMetricsHelper) obj2, (List) obj);
            case 2:
                return LaunchStopExecutionStateMachineActivity.bridgeToWorkNavigation$lambda$1((LaunchStopExecutionStateMachineActivity) obj2, (Result) obj);
            case 3:
                return EarningsListFragment.createRouter$lambda$1$2((EarningsListFragment) obj2, (OneTimeEvent) obj);
            case 4:
                return StopExecutionWorkflowV6Enhanced.LaunchLastHundredYardsStateMachine.before$lambda$0((StopExecutionWorkflowV6Enhanced.LaunchLastHundredYardsStateMachine) obj2, (JsonObjectBuilder) obj);
            default:
                return DocumentStepStateManager.componentNamesToActions$lambda$33((DocumentStepStateManager) obj2, (UiComponent) obj);
        }
    }
}
