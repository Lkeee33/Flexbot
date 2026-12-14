package a;

import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.rabbit.android.presentation.communication.InAppChatFragment;
import com.amazon.rabbit.android.stopdetail.PresentStopDetailView;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import com.amazon.rabbit.platform.tasks.aspects.AspectExecutorInteractor;
import com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager;
import com.amazon.rabbit.widgets.homescreen.di.WidgetComponent;
import com.amazon.rabbit.widgets.homescreen.navigation.WorkflowManager;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ v$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return C0760v.a((C0760v) obj2, (SqlPreparedStatement) obj);
            case 1:
                return InAppChatFragment.showHelpDialog$lambda$0((InAppChatFragment) obj2, (String) obj);
            case 2:
                return Boolean.valueOf(PresentStopDetailView.scrollToPendingBuildingOrFloor$lambda$1((String) obj2, (TreeNodeValue) obj));
            case 3:
                return StopExecutionWorkflowV6Enhanced.ViewStopSummary.after$lambda$0(obj2, obj);
            case 4:
                return AspectExecutorInteractor.provideContainer$lambda$0((Ref$ObjectRef) obj2, (Throwable) obj);
            default:
                return WidgetComponent.provideRewardsWidgetPresenter$lambda$0((YourDashboardWidgetStateManager) obj2, (WorkflowManager) obj);
        }
    }
}
