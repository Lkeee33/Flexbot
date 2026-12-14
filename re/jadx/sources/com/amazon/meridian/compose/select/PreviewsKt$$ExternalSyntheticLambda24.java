package com.amazon.meridian.compose.select;

import aws.sdk.kotlin.runtime.auth.credentials.internal.ssooidc.auth.SsoOidcAuthSchemeParameters;
import com.amazon.flex.scheduling.instantoffers.reach.LocationHealthCheck;
import com.amazon.flex.scheduling.instantoffers.reach.LocationHealthReport;
import com.amazon.rabbit.android.dvic.common.metrics.RabbitEventMetrics;
import com.amazon.rabbit.remoteconfig.dao.ConfigQueries;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PreviewsKt$$ExternalSyntheticLambda24 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PreviewsKt$$ExternalSyntheticLambda24(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return PreviewsKt.ClosedSelect$lambda$14$lambda$13$lambda$12((MeridianSelectOption) obj);
            case 1:
                return SsoOidcAuthSchemeParameters.copy$lambda$3((SsoOidcAuthSchemeParameters.Builder) obj);
            case 2:
                return LocationHealthReport._get_statusDescription_$lambda$0((LocationHealthCheck) obj);
            case 3:
                return RabbitEventMetrics.toLogMessage$lambda$0$0((Map.Entry) obj);
            default:
                return ConfigQueries.upsertRawRules$lambda$1((Function1) obj);
        }
    }
}
