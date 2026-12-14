package com.amplifyframework.predictions.aws.service;

import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.flex.scheduling.options.servicearea.view.ServiceAreaSelectionRDSModal;
import com.amazon.rabbit.android.business.pickup.UnknownPackageScanHandler;
import com.amazon.rabbit.android.onroad.intrinsics.RestoreFulfillmentsToPending;
import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceContainerItem;
import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceContractBuilder;
import com.amazon.rabbit.dvic.kmp.impl.business.photostore.PhotoHTTPURLNetworking;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class AWSComprehendService$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AWSComprehendService$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AWSComprehendService.comprehend$lambda$1((Throwable) obj);
            case 1:
                return ServiceAreaSelectionRDSModal.initializeModalFooter$lambda$0((UIMetric) obj);
            case 2:
                return Boolean.valueOf(UnknownPackageScanHandler.getMerchantAdditionalPickupGuardrailsEnrichmentData$lambda$0((String) obj));
            case 3:
                return RestoreFulfillmentsToPending.LENIENT_JSON$lambda$0((JsonBuilder) obj);
            case 4:
                return LoadingGuidanceContractBuilder.CONTAINER_DESCENDING_COMPARATOR$lambda$1((LoadingGuidanceContainerItem) obj);
            default:
                return PhotoHTTPURLNetworking.httpClient$lambda$0$0$0((JsonBuilder) obj);
        }
    }
}
