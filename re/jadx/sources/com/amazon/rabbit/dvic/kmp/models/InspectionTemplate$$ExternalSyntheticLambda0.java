package com.amazon.rabbit.dvic.kmp.models;

import com.amazon.driversafety.enforcement.processors.HardCorneringEnforcementProcessor;
import com.amazon.lastmile.itinerary.models.TransferDispatchWorkflowConstructData;
import com.amazon.lux.instrumentation.view.LuxConstraintLayout;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class InspectionTemplate$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ InspectionTemplate$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return InspectionTemplate._childSerializers$_anonymous_();
            case 1:
                return HardCorneringEnforcementProcessor.configuration_delegate$lambda$0();
            case 2:
                return TransferDispatchWorkflowConstructData.DispatchRoute._childSerializers$_anonymous_();
            case 3:
                return LuxConstraintLayout.luxCollectors_delegate$lambda$0();
            default:
                return String0_commonMainKt.d2v_enter_vin_title_delegate$lambda$0();
        }
    }
}
