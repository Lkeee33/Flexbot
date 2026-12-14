package com.amazon.lastmile.pickupsummarymodule;

import com.amazon.lastmile.helpercheckinflowmodule.NativeHelperCheckinFlowModulePackage;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class NativePickupSummaryModulePackage$$ExternalSyntheticLambda0 implements ReactModuleInfoProvider {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NativePickupSummaryModulePackage$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // com.facebook.react.module.model.ReactModuleInfoProvider
    public final Map getReactModuleInfos() {
        switch (this.$r8$classId) {
            case 0:
                return NativePickupSummaryModulePackage.lambda$getReactModuleInfoProvider$0();
            default:
                return NativeHelperCheckinFlowModulePackage.lambda$getReactModuleInfoProvider$0();
        }
    }
}
