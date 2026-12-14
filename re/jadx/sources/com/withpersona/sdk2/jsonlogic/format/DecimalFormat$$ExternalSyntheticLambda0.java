package com.withpersona.sdk2.jsonlogic.format;

import com.amazon.lastmile.mobile.services.rpc.RpcChannel;
import com.amazon.lastmile.navigation.TedpNavigationStateServiceDefinitionKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class DecimalFormat$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DecimalFormat$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return DecimalFormat.evaluateLogic$lambda$0((String) obj, ((Double) obj2).doubleValue());
            default:
                return TedpNavigationStateServiceDefinitionKt.TedpNavigationStateServiceDefinition$lambda$0((RpcChannel) obj, (Integer) obj2);
        }
    }
}
