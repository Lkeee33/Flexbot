package com.amazon.rabbit.android.robot.startrobotmission;

import com.amazon.rabbit.returns.business.revy.ftux.RevyADOLFtuxControllerImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class StartRobotMissionView$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ StartRobotMissionView$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return StartRobotMissionView.showPermanentFailureContent$lambda$0((StartRobotMissionView) this.f$0, (StartRobotMissionCommand.ShowPermanentFailureModal) this.f$1);
            default:
                return RevyADOLFtuxControllerImpl.maybeShowFtux$lambda$2((Ref$BooleanRef) this.f$0, (Function0) this.f$1);
        }
    }
}
