package com.amazon.rabbit.android.business.pickup;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualPickupMetricsHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016J6\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016J>\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0016Jg\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/business/pickup/VirtualPickupMetricsHelper;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "recordAssignedToOtherMetric", "", "stopId", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "workflow", "recordIDDifferentMetric", MetricsConstants.DESCRIPTION, ShipperContainerMessagePayload.SERVICE_AREA_ID, "recordLimitVirtualPickupMetric", "itemCount", "", TelemetryAlertPayloadKey.MAGNITUDE, "recordMerchantEnrichmentDataMetric", OptionalModuleUtils.BARCODE, "percentValue", "", "errorType", MadsConstants.DURATION_MS, "", "status", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class VirtualPickupMetricsHelper {
    public static final String BLOCK_MFN_PICKUP_BASED_ON_IDS = "block_mfn_pickup_based_on_ids";
    public static final String CURRENT_STOP_NULL = "current_stop_null";
    public static final String MERCHANT_ADDITIONAL_PICKUP_GUARDRAILS_ENRICHMENT_DATA = "merchant_additional_pickup_guardrails_enrichment_data";
    public static final String RESTRICTED_VIRTUAL_PICKUP = "restricted_virtual_pickup";
    public static final String VIRTUAL_PICKUP_BLOCK_SUCCESS = "virtual_pickup_block_success";
    private final IRabbitEventClient eventClient;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_SCANNED_PACKAGE);

    /* JADX INFO: compiled from: VirtualPickupMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/business/pickup/VirtualPickupMetricsHelper$Companion;", "", "<init>", "()V", "rabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "getRabbitMetric", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "RESTRICTED_VIRTUAL_PICKUP", "", "VIRTUAL_PICKUP_BLOCK_SUCCESS", "CURRENT_STOP_NULL", "BLOCK_MFN_PICKUP_BASED_ON_IDS", "MERCHANT_ADDITIONAL_PICKUP_GUARDRAILS_ENRICHMENT_DATA", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RabbitMetric getRabbitMetric() {
            return VirtualPickupMetricsHelper.rabbitMetric;
        }
    }

    @Inject
    public VirtualPickupMetricsHelper(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
    }

    public static /* synthetic */ void recordMerchantEnrichmentDataMetric$default(VirtualPickupMetricsHelper virtualPickupMetricsHelper, String str, List list, String str2, Double d2, String str3, Long l2, Boolean bool, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            d2 = null;
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            l2 = null;
        }
        if ((i2 & 64) != 0) {
            bool = null;
        }
        if ((i2 & 128) != 0) {
            num = null;
        }
        virtualPickupMetricsHelper.recordMerchantEnrichmentDataMetric(str, list, str2, d2, str3, l2, bool, num);
    }

    public void recordAssignedToOtherMetric(String stopId, List<String> trIds, String workflow) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        RabbitMetric rabbitMetric2 = rabbitMetric;
        rabbitMetric2.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric2.addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIds);
        rabbitMetric2.addAttribute(EventAttributes.WORKFLOW_TYPE, workflow);
        rabbitMetric2.addAttribute(EventAttributes.VERSION, RESTRICTED_VIRTUAL_PICKUP);
        this.eventClient.record(rabbitMetric2);
    }

    public void recordIDDifferentMetric(String stopId, List<String> trIds, String workflow, String description, String serviceAreaId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
        RabbitMetric rabbitMetric2 = rabbitMetric;
        rabbitMetric2.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric2.addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIds);
        rabbitMetric2.addAttribute(EventAttributes.WORKFLOW_TYPE, workflow);
        rabbitMetric2.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric2.addAttribute(EventAttributes.SERVICE_AREA_ID, serviceAreaId);
        rabbitMetric2.addAttribute(EventAttributes.VERSION, RESTRICTED_VIRTUAL_PICKUP);
        this.eventClient.record(rabbitMetric2);
    }

    public void recordLimitVirtualPickupMetric(String stopId, List<String> trIds, String workflow, String description, int itemCount, String magnitude) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(magnitude, "magnitude");
        RabbitMetric rabbitMetric2 = rabbitMetric;
        rabbitMetric2.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric2.addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIds);
        rabbitMetric2.addAttribute(EventAttributes.WORKFLOW_TYPE, workflow);
        rabbitMetric2.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric2.addMetric(EventMetrics.ITEM_COUNT, (Number) Integer.valueOf(itemCount));
        rabbitMetric2.addAttribute(EventAttributes.MAGNITUDE, magnitude);
        rabbitMetric2.addAttribute(EventAttributes.VERSION, RESTRICTED_VIRTUAL_PICKUP);
        this.eventClient.record(rabbitMetric2);
    }

    public void recordMerchantEnrichmentDataMetric(String stopId, List<String> trIds, String barcode, Double percentValue, String errorType, Long durationMs, Boolean status, Integer itemCount) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        RabbitMetric rabbitMetric2 = rabbitMetric;
        rabbitMetric2.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric2.addAttribute(EventAttributes.WORKFLOW_TYPE, MERCHANT_ADDITIONAL_PICKUP_GUARDRAILS_ENRICHMENT_DATA);
        rabbitMetric2.addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIds);
        rabbitMetric2.addAttribute(EventAttributes.SCANNABLE_ID, barcode);
        if (percentValue != null) {
            rabbitMetric2.addAttribute(EventAttributes.MAGNITUDE, String.valueOf(percentValue.doubleValue()));
        }
        if (errorType != null) {
            rabbitMetric2.addAttribute(EventAttributes.ERROR_TYPE, errorType);
        }
        if (durationMs != null) {
            rabbitMetric2.addMetric(EventMetrics.DURATION, (Number) Long.valueOf(durationMs.longValue()));
        }
        if (status != null) {
            rabbitMetric2.addAttribute(EventAttributes.STATUS, String.valueOf(status.booleanValue()));
        }
        if (itemCount != null) {
            rabbitMetric2.addMetric(EventMetrics.ITEM_COUNT, (Number) Integer.valueOf(itemCount.intValue()));
        }
        this.eventClient.record(rabbitMetric2);
    }
}
