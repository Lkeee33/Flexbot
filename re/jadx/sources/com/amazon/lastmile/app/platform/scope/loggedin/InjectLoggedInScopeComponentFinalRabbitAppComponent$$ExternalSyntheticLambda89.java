package com.amazon.lastmile.app.platform.scope.loggedin;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class InjectLoggedInScopeComponentFinalRabbitAppComponent$$ExternalSyntheticLambda89 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ InjectLoggedInScopeComponentFinalRabbitAppComponent f$0;

    public /* synthetic */ InjectLoggedInScopeComponentFinalRabbitAppComponent$$ExternalSyntheticLambda89(InjectLoggedInScopeComponentFinalRabbitAppComponent injectLoggedInScopeComponentFinalRabbitAppComponent, int i2) {
        this.$r8$classId = i2;
        this.f$0 = injectLoggedInScopeComponentFinalRabbitAppComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        InjectLoggedInScopeComponentFinalRabbitAppComponent injectLoggedInScopeComponentFinalRabbitAppComponent = this.f$0;
        switch (i2) {
            case 0:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_bluetoothConnector_factory_$lambda$0(injectLoggedInScopeComponentFinalRabbitAppComponent);
            default:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_analyticsClientIncidentReportMetric_$lambda$0(injectLoggedInScopeComponentFinalRabbitAppComponent);
        }
    }
}
