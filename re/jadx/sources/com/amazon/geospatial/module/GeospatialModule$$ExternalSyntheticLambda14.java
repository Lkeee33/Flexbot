package com.amazon.geospatial.module;

import com.amazon.rabbit.activityhub.statemachine.compliments.ComplimentsStateMachineSynchronizer;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbitjj.qualification.GetAllUserQualificationsResponse;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class GeospatialModule$$ExternalSyntheticLambda14 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ GeospatialModule$$ExternalSyntheticLambda14(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return GeospatialModule.recommendedStationRegions_delegate$lambda$0();
            case 1:
                return ComplimentsStateMachineSynchronizer.loadStateMachineStream$lambda$1();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return String1_commonMainKt.vehicle_inspection_checklist_no_issues_delegate$lambda$0();
            case 4:
                return Unit.INSTANCE;
            case 5:
                return GetAllUserQualificationsResponse._childSerializers$_anonymous_();
            default:
                return NavigationViewV2.configManager_delegate$lambda$0();
        }
    }
}
