package com.withpersona.sdk2.inquiry.governmentid;

import android.app.Activity;
import com.amazon.rabbit.android.communication.brics.selectconversations.SelectConversationsView;
import com.amazon.rabbit.android.communication.model.ConversationAdapted;
import com.amazon.rabbit.android.keyforbusiness.feedback.statemachine.SecureAccessFeedbackStateMachineLauncher;
import com.amazon.rabbit.android.presentation.connecteddevices.ForegroundActivityTracker;
import com.amazon.rabbit.android.presentation.toolbarlayout.PlatformToolbarLayoutRouter;
import com.amazon.rabbit.platform.tasks.statemachine.StateMachineLaunchRequest;
import com.squareup.workflow1.WorkflowAction;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class GovernmentIdWorkflow$render$3$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ GovernmentIdWorkflow$render$3$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return GovernmentIdWorkflow.AnonymousClass3.invokeSuspend$lambda$0((GovernmentIdWorkflow) obj2, (WorkflowAction.Updater) obj);
            case 1:
                return SelectConversationsView.setup$lambda$1((SelectConversationsView) obj2, (ConversationAdapted) obj);
            case 2:
                return SecureAccessFeedbackStateMachineLauncher.launchStateMachine$lambda$0((SecureAccessFeedbackStateMachineLauncher) obj2, (StateMachineLaunchRequest) obj);
            case 3:
                return Boolean.valueOf(ForegroundActivityTracker.onActivityStarted$lambda$0((Activity) obj2, (WeakReference) obj));
            default:
                return PlatformToolbarLayoutRouter.onBind$lambda$0((PlatformToolbarLayoutRouter) obj2, ((Boolean) obj).booleanValue());
        }
    }
}
