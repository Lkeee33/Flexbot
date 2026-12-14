package com.amazon.flex.scheduling.dashboard.ui;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.smithy.kotlin.runtime.http.engine.internal.HttpClientMetrics;
import aws.smithy.kotlin.runtime.telemetry.metrics.AsyncMeasurement;
import com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState;
import com.amazon.rabbit.onroad.workflow.StopExecutionFilterSelectedFulfillmentDataWorkflowV2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class InstantOffersSectionKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InstantOffersSectionKt$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return InstantOffersSectionKt.InstantOffersSection$lambda$1$0$1$0((InstantOffersCardState) obj2, (SemanticsPropertyReceiver) obj);
            case 1:
                return HttpClientMetrics.requestsConcurrencyLimitHandle$lambda$1((HttpClientMetrics) obj2, (AsyncMeasurement) obj);
            default:
                return StopExecutionFilterSelectedFulfillmentDataWorkflowV2.SetPackagesFilterInput.after$lambda$0(obj2, obj);
        }
    }
}
