package androidx.compose.material;

import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.delivery.displaydeliverysummary.DisplayDeliverySummaryCommand;
import com.amazon.rabbit.android.delivery.displaydeliverysummary.DisplayDeliverySummaryRouter;
import com.squareup.workflow1.StatefulWorkflow;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import com.withpersona.sdk2.inquiry.governmentid.cameraScreen.BasicGovIdCaptureViewController;
import com.withpersona.sdk2.inquiry.governmentid.databinding.Pi2GovernmentidCameraBinding;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.InputCheckboxGroup;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner;
import com.withpersona.sdk2.inquiry.steps.ui.components.InputCheckboxGroupComponentKt;
import com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInputCheckboxGroupBinding;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DrawerKt$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DrawerKt$$ExternalSyntheticLambda15(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(DrawerKt.BottomDrawer_Gs3lGvM$lambda$0$1$3$0$0((BottomDrawerState) this.f$0, (CoroutineScope) this.f$1));
            case 1:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_onDutySessionScopedInstances_$lambda$2$1$2$0$0$0((InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent) this.f$0, (Ref$ObjectRef) this.f$1);
            case 2:
                return BaseTexMexInfoProvider.getDefaultConfigFile$lambda$0((String) this.f$0, (String) this.f$1);
            case 3:
                return DisplayDeliverySummaryRouter.handleCommand$lambda$0((DisplayDeliverySummaryRouter) this.f$0, (DisplayDeliverySummaryCommand.Complete) this.f$1);
            case 4:
                return DocumentWorkflow.render$lambda$23((DocumentWorkflow) this.f$0, (StatefulWorkflow.RenderContext) this.f$1);
            case 5:
                return BasicGovIdCaptureViewController.playEntryAnimation$lambda$36$lambda$35((BasicGovIdCaptureViewController) this.f$0, (Pi2GovernmentidCameraBinding) this.f$1);
            case 6:
                return CameraScreenRunner.showRendering$lambda$13((SelfieWorkflow.Screen.CameraScreen) this.f$0, (CameraScreenRunner) this.f$1);
            default:
                return InputCheckboxGroupComponentKt.makeView$lambda$5$lambda$4((InputCheckboxGroup) this.f$0, (Pi2UiInputCheckboxGroupBinding) this.f$1);
        }
    }
}
