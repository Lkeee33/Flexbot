package com.amazon.rabbit.android.app.platform;

import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class InjectRabbitAppComponent$$ExternalSyntheticLambda90 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Ref$ObjectRef f$0;

    public /* synthetic */ InjectRabbitAppComponent$$ExternalSyntheticLambda90(Ref$ObjectRef ref$ObjectRef, int i2) {
        this.$r8$classId = i2;
        this.f$0 = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        switch (i2) {
            case 0:
                return InjectRabbitAppComponent._get_connectedDevicesController_$lambda$0$0$3$1$0$0$0$0(ref$ObjectRef);
            case 1:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_deviceEligibilityConfigManager_$lambda$0$0$0$0$0$0(ref$ObjectRef);
            default:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_deviceEligibilityConfigManager_$lambda$0$0$0$0$0$0(ref$ObjectRef);
        }
    }
}
