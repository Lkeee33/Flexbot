package app.cash.sqldelight;

import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.ui.focus.FocusState;
import com.amazon.flex.scheduling.offers.liveness.validation.presentation.BuseyLivenessValidationViewModel;
import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.maps.engagement.widget.annotation.AnnotationEvent;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation;
import com.amazon.rabbit.android.presentation.pickup.PackageSelectionListFragment;
import com.amazon.rabbit.onroad.workflow.StopExecutionConsolidateAndSaveUpdatesWorkflowV4;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class BaseTransacterImpl$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BaseTransacterImpl$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return BaseTransacterImpl.notifyQueries$lambda$4((LinkedHashSet) obj2, (String) obj);
            case 1:
                return SelectionManager._get_modifier_$lambda$2((SelectionManager) obj2, (FocusState) obj);
            case 2:
                return BuseyLivenessValidationViewModel.validateChallenge$lambda$1((BuseyLivenessValidationViewModel) obj2, (Unit) obj);
            case 3:
                return Boolean.valueOf(MediaAnnotationController.handleAnnotationEvent$lambda$4((AnnotationEvent.Deleted) obj2, (MediaAnnotation) obj));
            case 4:
                return PackageSelectionListFragment.initView$lambda$0$0((PackageSelectionListFragment) obj2, ((Integer) obj).intValue());
            case 5:
                return StopExecutionConsolidateAndSaveUpdatesWorkflowV4.SaveFulfillmentUpdates.before$lambda$0((StopExecutionConsolidateAndSaveUpdatesWorkflowV4.SaveFulfillmentUpdates) obj2, (JsonObjectBuilder) obj);
            default:
                return DocumentWorkflow.run$lambda$60$lambda$59((DocumentWorkflow.State) obj2, (WorkflowAction.Updater) obj);
        }
    }
}
