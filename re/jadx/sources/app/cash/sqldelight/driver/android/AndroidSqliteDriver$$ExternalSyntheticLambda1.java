package app.cash.sqldelight.driver.android;

import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifierNode;
import androidx.compose.ui.autofill.FillableData;
import aws.smithy.kotlin.runtime.http.engine.HttpClientEngineBase;
import com.amazon.geo.routingv2.ui.consumers.NavigationVoiceConsumerImpl;
import com.amazon.rabbit.android.accesspoints.presentation.adol.AlternateDropoffLocationRouter;
import com.amazon.rabbit.android.scanner.CameraScannerFragment;
import com.amazon.rabbit.onroad.workflow.StopExecutionFilterSelectedFulfillmentDataWorkflowV2;
import com.amazon.rabbit.routeassignment.presentation.routereadywithcart.AutoAssignRouteReadyWithCartInteractor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class AndroidSqliteDriver$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AndroidSqliteDriver$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return AndroidSqliteDriver.executeQuery_0yMERmw$lambda$12((Function1) obj2, (AndroidStatement) obj);
            case 1:
                return Boolean.valueOf(CoreTextFieldSemanticsModifierNode.applySemantics$lambda$1((CoreTextFieldSemanticsModifierNode) obj2, (FillableData) obj));
            case 2:
                return HttpClientEngineBase.close$lambda$0((HttpClientEngineBase) obj2, (Throwable) obj);
            case 3:
                return NavigationVoiceConsumerImpl.onDestroy$lambda$0((NavigationVoiceConsumerImpl) obj2, (Throwable) obj);
            case 4:
                return AlternateDropoffLocationRouter.handleCommand$lambda$1((AlternateDropoffLocationRouter) obj2, obj);
            case 5:
                return CameraScannerFragment.setupBarcodeObservables$lambda$0((CameraScannerFragment) obj2, (String) obj);
            case 6:
                return StopExecutionFilterSelectedFulfillmentDataWorkflowV2.GetRequiredIds.after$lambda$0(obj2, obj);
            default:
                return AutoAssignRouteReadyWithCartInteractor.determineRouteOverviewEligibility$lambda$1$0((AutoAssignRouteReadyWithCartInteractor) obj2, ((Boolean) obj).booleanValue());
        }
    }
}
