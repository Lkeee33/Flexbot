package com.amazon.rabbit.doorstepservices.metrics.fresh;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.math.BigDecimal;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceReconciliationMetricsHelper.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\u0001,B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016JP\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016J8\u0010\u0015\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016JP\u0010\u0016\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J0\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J?\u0010\u001e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010\"JT\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/metrics/fresh/InvoiceReconciliationMetricsHelper;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "recordInvoiceAcknowledgementButtonClickedMetric", "", "addressId", "", "stopId", "uiElement", "recordInvoiceStateMachineTimeMetric", "rabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", OTPStateMachineConstants.TR_ID, ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "status", "isSuccess", "", "errorType", "recordShowInvoiceContinueButtonClickedMetric", "recordConfirmInvoiceButtonClickedMetric", "problemItemCount", "", "totalNumberOfItems", "hasDataConnectivity", "recordAmountCollectedMetric", "amountToBeCollected", "Ljava/math/BigDecimal;", "recordIfTransporterIsInGeofence", "isInsideGeofence", "distanceFromActualGeofenceInMeters", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Float;)V", "recordInvoiceImageMetrics", GlanceViewTracker.JSON_KEY_ITEM_ID, "trId", "scannableId", MetricsConstants.DESCRIPTION, "attemptedURL", "actualURL", "bitmapSize", "success", "InvoiceReconciliationMetricAttributes", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class InvoiceReconciliationMetricsHelper {
    private final IRabbitEventClient eventClient;

    /* JADX INFO: compiled from: InvoiceReconciliationMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/metrics/fresh/InvoiceReconciliationMetricsHelper$InvoiceReconciliationMetricAttributes;", "", "<init>", "()V", "INVOICE_RECONCILIATION_DELIVERY", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvoiceReconciliationMetricAttributes {
        public static final InvoiceReconciliationMetricAttributes INSTANCE = new InvoiceReconciliationMetricAttributes();
        public static final String INVOICE_RECONCILIATION_DELIVERY = "invoice_reconciliation_delivery";

        private InvoiceReconciliationMetricAttributes() {
        }
    }

    @Inject
    public InvoiceReconciliationMetricsHelper(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
    }

    public void recordAmountCollectedMetric(String trIdList, String scannableIds, String addressId, String stopId, BigDecimal amountToBeCollected) {
        Intrinsics.checkNotNullParameter(trIdList, "trIdList");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(amountToBeCollected, "amountToBeCollected");
        this.eventClient.record(new RabbitMetric(EventNames.USER_COLLECTED_PAYMENT).addAttribute(EventAttributes.WORKFLOW_TYPE, InvoiceReconciliationMetricAttributes.INVOICE_RECONCILIATION_DELIVERY).addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIdList).addAttribute(EventAttributes.SCANNABLE_ID, scannableIds).addAttribute(EventAttributes.STOP_ID, stopId).addAttribute(EventAttributes.ADDRESS_ID, addressId).addMetric(EventMetrics.CASH_CHANGE_RETURNED, (Number) amountToBeCollected));
    }

    public void recordConfirmInvoiceButtonClickedMetric(RabbitMetric rabbitMetric, String uiElement, String trIdList, String scannableIds, String stopId, String addressId, int problemItemCount, int totalNumberOfItems, boolean hasDataConnectivity) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "rabbitMetric");
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        Intrinsics.checkNotNullParameter(trIdList, "trIdList");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.eventClient.record(rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiElement).addAttribute(EventAttributes.WORKFLOW_TYPE, InvoiceReconciliationMetricAttributes.INVOICE_RECONCILIATION_DELIVERY).addAttribute(EventAttributes.SCANNABLE_ID, scannableIds).addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIdList).addAttribute(EventAttributes.STOP_ID, stopId).addAttribute(EventAttributes.ADDRESS_ID, addressId).addAttribute(EventAttributes.IS_NETWORK_CONNECTED, String.valueOf(hasDataConnectivity)).addMetric(EventMetrics.PROBLEM_ITEM_COUNT, (Number) Integer.valueOf(problemItemCount)).addMetric(EventMetrics.ITEM_COUNT, (Number) Integer.valueOf(totalNumberOfItems)).stopTimer(EventMetrics.DURATION));
    }

    public void recordIfTransporterIsInGeofence(String stopId, String trIdList, String scannableIds, String addressId, boolean isInsideGeofence, Float distanceFromActualGeofenceInMeters) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIdList, "trIdList");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.eventClient.record(new RabbitMetric(EventNames.APP_DETECTED_USER_INSIDE_GEOFENCE).addAttribute(EventAttributes.WORKFLOW_TYPE, InvoiceReconciliationMetricAttributes.INVOICE_RECONCILIATION_DELIVERY).addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIdList).addAttribute(EventAttributes.STOP_ID, stopId).addAttribute(EventAttributes.SCANNABLE_ID, scannableIds).addAttribute(EventAttributes.ADDRESS_ID, addressId).addSuccessMetric(isInsideGeofence).addMetric(EventMetrics.DISTANCE_FROM_ACTUAL_GEOFENCE, (Number) distanceFromActualGeofenceInMeters));
    }

    public void recordInvoiceAcknowledgementButtonClickedMetric(String addressId, String stopId, String uiElement) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        this.eventClient.record(new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT).addAttribute(EventAttributes.WORKFLOW_TYPE, InvoiceReconciliationMetricAttributes.INVOICE_RECONCILIATION_DELIVERY).addAttribute(EventAttributes.UI_ELEMENT, uiElement).addAttribute(EventAttributes.ADDRESS_ID, addressId).addAttribute(EventAttributes.STOP_ID, stopId));
    }

    public void recordInvoiceImageMetrics(String itemId, String trId, String scannableId, String description, String attemptedURL, String actualURL, boolean hasDataConnectivity, int bitmapSize, boolean success) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(actualURL, "actualURL");
        this.eventClient.record(new RabbitMetric(EventNames.APP_PROCESSED_IMAGE).addAttribute(EventAttributes.WORKFLOW_TYPE, InvoiceReconciliationMetricAttributes.INVOICE_RECONCILIATION_DELIVERY).addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trId).addAttribute(EventAttributes.SCANNABLE_ID, scannableId).addAttribute(EventAttributes.ITEM_TYPE, itemId).addAttribute(EventAttributes.DESCRIPTION, description).addAttribute(EventAttributes.URL, attemptedURL).addAttribute(EventAttributes.MAGNITUDE, actualURL).addAttribute(EventAttributes.IS_NETWORK_CONNECTED, String.valueOf(hasDataConnectivity)).addMetric(EventMetrics.FILE_SIZE_BYTES, (Number) Integer.valueOf(bitmapSize)).addSuccessMetric(success));
    }

    public void recordInvoiceStateMachineTimeMetric(RabbitMetric rabbitMetric, String stopId, String trIdList, String addressId, String scannableIds, String status, boolean isSuccess, String errorType) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "rabbitMetric");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIdList, "trIdList");
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric.addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIdList);
        rabbitMetric.addAttribute(EventAttributes.ADDRESS_ID, addressId);
        rabbitMetric.addAttribute(EventAttributes.SCANNABLE_ID, scannableIds);
        rabbitMetric.addAttribute(EventAttributes.STATUS, status);
        rabbitMetric.addAttribute(EventAttributes.ERROR_TYPE, errorType);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, InvoiceReconciliationMetricAttributes.INVOICE_RECONCILIATION_DELIVERY);
        rabbitMetric.stopTimer(EventMetrics.DURATION);
        rabbitMetric.addSuccessMetric(isSuccess);
        this.eventClient.record(rabbitMetric);
    }

    public void recordShowInvoiceContinueButtonClickedMetric(RabbitMetric rabbitMetric, String uiElement, String trIdList, String scannableIds, String stopId, String addressId) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "rabbitMetric");
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        Intrinsics.checkNotNullParameter(trIdList, "trIdList");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.eventClient.record(rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiElement).addAttribute(EventAttributes.WORKFLOW_TYPE, InvoiceReconciliationMetricAttributes.INVOICE_RECONCILIATION_DELIVERY).addAttribute(EventAttributes.SCANNABLE_ID, scannableIds).addAttribute(EventAttributes.TRANSPORT_REQUEST_ID, trIdList).addAttribute(EventAttributes.STOP_ID, stopId).addAttribute(EventAttributes.ADDRESS_ID, addressId).stopTimer(EventMetrics.DURATION));
    }
}
