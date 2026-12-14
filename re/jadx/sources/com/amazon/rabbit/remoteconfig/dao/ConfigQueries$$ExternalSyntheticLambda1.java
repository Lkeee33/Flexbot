package com.amazon.rabbit.remoteconfig.dao;

import androidx.compose.material3.DefaultTwoRowsTopAppBarOverride;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.sdk.kotlin.runtime.auth.credentials.internal.ssooidc.endpoints.SsoOidcEndpointParameters;
import com.amazon.rabbit.android.dvic.common.metrics.RabbitEventMetrics;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ConfigQueries$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ConfigQueries$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ConfigQueries.getRawRulesVersion$lambda$1((String) obj);
            case 1:
                return DefaultTwoRowsTopAppBarOverride.TwoRowsTopAppBar$lambda$20$lambda$19((SemanticsPropertyReceiver) obj);
            case 2:
                return SsoOidcEndpointParameters.copy$lambda$3((SsoOidcEndpointParameters.Builder) obj);
            default:
                return RabbitEventMetrics.toLogMessage$lambda$0$1((Map.Entry) obj);
        }
    }
}
