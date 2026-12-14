package androidx.compose.foundation;

import android.app.Dialog;
import com.amazon.flex.scheduling.dashboard.ui.TodayDashboardScreenKt;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.incidentreport.presentation.IncidentReportSummaryPresenter;
import com.amazon.rabbit.activityhub.standingsV3.category.factor.FactorCardRecyclerViewAdaptor;
import com.amazon.rabbit.android.presentation.drivertovehicle.LaunchPpsDVICWorkflowStateMachineActivity;
import com.amazon.rabbit.android.stopdetail.uitree.StopHierarchyComponentManagerImpl;
import com.amazon.rabbit.incidentreport.presentation.IncidentReportSummaryRenderer;
import com.withpersona.sdk2.inquiry.governmentid.Screen;
import com.withpersona.sdk2.inquiry.governmentid.reviewCaptureScreen.GovernmentIdReviewRunner;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt__SequencesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnifierNode$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MagnifierNode$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return MagnifierNode.applySemantics$lambda$0((MagnifierNode) obj);
            case 1:
                return TodayDashboardScreenKt.TodayDashboardScreen$lambda$0$0$3$0((Function1) obj);
            case 2:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_loggedInScopedInstances_$lambda$5((InjectLoggedInScopeComponentFinalRabbitAppComponent) obj);
            case 3:
                return FactorCardRecyclerViewAdaptor.showLearningRecommendationModal$lambda$0((Dialog) obj);
            case 4:
                return LaunchPpsDVICWorkflowStateMachineActivity.onBackPressed$lambda$0((LaunchPpsDVICWorkflowStateMachineActivity) obj);
            case 5:
                return Boolean.valueOf(StopHierarchyComponentManagerImpl.isEnhancedLocationCardEnabled_delegate$lambda$0((StopHierarchyComponentManagerImpl) obj));
            case 6:
                return IncidentReportSummaryRenderer.createEditOptions$lambda$4((IncidentReportSummaryPresenter.Model.Summary) obj);
            case 7:
                return GovernmentIdReviewRunner.showRendering$lambda$0((Screen.ReviewScreen) obj);
            case 8:
                return CameraScreenRunner.showRendering$lambda$15((SelfieWorkflow.Screen.CameraScreen) obj);
            default:
                return SequencesKt__SequencesKt.generateSequence$lambda$1$SequencesKt__SequencesKt(obj);
        }
    }
}
