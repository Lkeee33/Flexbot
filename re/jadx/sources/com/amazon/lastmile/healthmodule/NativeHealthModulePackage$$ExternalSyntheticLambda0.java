package com.amazon.lastmile.healthmodule;

import com.amazon.lastmile.pickupmodule.NativePickupModulePackage;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class NativeHealthModulePackage$$ExternalSyntheticLambda0 implements ReactModuleInfoProvider {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NativeHealthModulePackage$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // com.facebook.react.module.model.ReactModuleInfoProvider
    public final Map getReactModuleInfos() {
        switch (this.$r8$classId) {
            case 0:
                return NativeHealthModulePackage.lambda$getReactModuleInfoProvider$0();
            default:
                return NativePickupModulePackage.lambda$getReactModuleInfoProvider$0();
        }
    }
}
