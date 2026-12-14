package androidx.compose.foundation;

import androidx.compose.material3.AppBarColumnKt;
import androidx.compose.runtime.State;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.incidentreport.presentation.IncidentReportSummaryPresenter;
import com.amazon.maps.visualnav.poi.PoiManagerImpl;
import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import com.amazon.rabbit.incidentreport.presentation.IncidentReportSummaryRenderer;
import com.withpersona.sdk2.inquiry.governmentid.Screen;
import com.withpersona.sdk2.inquiry.governmentid.cameraScreen.BasicGovIdCaptureViewController;
import com.withpersona.sdk2.inquiry.governmentid.reviewCaptureScreen.GovernmentIdReviewRunner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnifierNode$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MagnifierNode$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return MagnifierNode.getAnchorPositionInRoot_F1C5BW0$lambda$0((MagnifierNode) obj);
            case 1:
                return AppBarColumnKt.AppBarColumn$lambda$1$lambda$0((State) obj);
            case 2:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_loggedInScopedInstances_$lambda$6((InjectLoggedInScopeComponentFinalRabbitAppComponent) obj);
            case 3:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_unsupportedInstructionsConfigManager_$lambda$0((InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent) obj);
            case 4:
                return PoiManagerImpl.handleEvStationPoiError$lambda$0((Throwable) obj);
            case 5:
                return InjectRabbitAppComponent._get_appScopedInstances_$lambda$17$0((InjectRabbitAppComponent) obj);
            case 6:
                return IncidentReportSummaryRenderer.createEditOptions$lambda$5((IncidentReportSummaryPresenter.Model.Summary) obj);
            case 7:
                return BasicGovIdCaptureViewController.bind$lambda$12$lambda$6((Function0) obj);
            default:
                return GovernmentIdReviewRunner.showRendering$lambda$1((Screen.ReviewScreen) obj);
        }
    }
}
