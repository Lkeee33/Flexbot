package com.amazon.rabbit.android.app.platform;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class InjectRabbitAppComponent$$ExternalSyntheticLambda42 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ InjectRabbitAppComponent f$0;

    public /* synthetic */ InjectRabbitAppComponent$$ExternalSyntheticLambda42(InjectRabbitAppComponent injectRabbitAppComponent, int i2) {
        this.$r8$classId = i2;
        this.f$0 = injectRabbitAppComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        InjectRabbitAppComponent injectRabbitAppComponent = this.f$0;
        switch (i2) {
            case 0:
                return InjectRabbitAppComponent._get_appScopedInstances_$lambda$0(injectRabbitAppComponent);
            default:
                return InjectRabbitAppComponent._get_appScopedInstances_$lambda$19$0(injectRabbitAppComponent);
        }
    }
}
