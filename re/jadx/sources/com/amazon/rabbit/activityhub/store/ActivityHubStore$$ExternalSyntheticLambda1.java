package com.amazon.rabbit.activityhub.store;

import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsFragment;
import com.amazon.flex.scheduling.reservations.workschedule.data.ScheduledAssignmentModel;
import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.rabbit.android.presentation.biometrics.liveness.LivenessCheckView;
import com.amazon.rabbit.communication.homescreen.presentation.NewsFeedFragment;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import com.withpersona.sdk2.camera.CameraProperties;
import com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ActivityHubStore$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ActivityHubStore$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return ActivityHubStore.getDriverLifetimeCompliments$lambda$0((ActivityHubStore) obj2, (String) obj);
            case 1:
                return AssignmentDetailsFragment.createRouter$lambda$0$2$0((AssignmentDetailsFragment) obj2, (ScheduledAssignmentModel) obj);
            case 2:
                return LivenessCheckView.showHelpDialog$lambda$0((LivenessCheckView) obj2, (String) obj);
            case 3:
                return NewsFeedFragment.onViewCreated$lambda$1((NewsFeedFragment) obj2, (List) obj);
            case 4:
                return StopExecutionWorkflowV6Enhanced.ConsolidateInProgressUpdates.before$lambda$0((StopExecutionWorkflowV6Enhanced.ConsolidateInProgressUpdates) obj2, (JsonObjectBuilder) obj);
            default:
                return SelfieStepStateManager.renderAcquireNextPose$lambda$6((SelfieStepStateManager) obj2, (CameraProperties.FacingMode) obj);
        }
    }
}
