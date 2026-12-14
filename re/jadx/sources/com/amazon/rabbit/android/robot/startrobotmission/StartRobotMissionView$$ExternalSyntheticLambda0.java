package com.amazon.rabbit.android.robot.startrobotmission;

import com.amazon.rabbit.activityhub.presentation.BaseFeatureStateMachineActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class StartRobotMissionView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ StartRobotMissionView$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return StartRobotMissionView.showFailureContent$lambda$0((StartRobotMissionView) this.f$0, (StartRobotMissionCommand.ShowOperationFailedModal) this.f$1);
            default:
                return BaseFeatureStateMachineActivity.C17921.handleOnBackPressed$lambda$0((BaseFeatureStateMachineActivity.C17921) this.f$0, (BaseFeatureStateMachineActivity) this.f$1);
        }
    }
}
