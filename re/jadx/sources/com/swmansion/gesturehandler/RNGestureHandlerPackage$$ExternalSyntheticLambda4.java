package com.swmansion.gesturehandler;

import com.amazon.lastmile.dvicpreferencesmodule.NativeDvicPreferencesModulePackage;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class RNGestureHandlerPackage$$ExternalSyntheticLambda4 implements ReactModuleInfoProvider {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RNGestureHandlerPackage$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // com.facebook.react.module.model.ReactModuleInfoProvider
    public final Map getReactModuleInfos() {
        switch (this.$r8$classId) {
            case 0:
                return RNGestureHandlerPackage.getReactModuleInfoProvider$lambda$0();
            default:
                return NativeDvicPreferencesModulePackage.lambda$getReactModuleInfoProvider$0();
        }
    }
}
