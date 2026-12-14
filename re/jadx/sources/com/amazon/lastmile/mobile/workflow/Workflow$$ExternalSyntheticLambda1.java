package com.amazon.lastmile.mobile.workflow;

import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.rabbit.android.robot.trackrobotmission.TrackRobotMissionBuilder;
import com.amazon.rabbit.android.robot.trackrobotmission.TrackRobotMissionContract;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class Workflow$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Workflow$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Workflow.error$lambda$0((Ref$IntRef) this.f$0, (Workflow) this.f$1);
            case 1:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_routeAssignmentOrchestratorImpl_$lambda$0$0$2$0((InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent) this.f$0, (Ref$ObjectRef) this.f$1);
            default:
                return TrackRobotMissionBuilder.createMetrics$lambda$0((TrackRobotMissionBuilder) this.f$0, (TrackRobotMissionContract) this.f$1);
        }
    }
}
