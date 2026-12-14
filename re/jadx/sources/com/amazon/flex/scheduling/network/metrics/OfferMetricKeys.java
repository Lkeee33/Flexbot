package com.amazon.flex.scheduling.network.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: OfferMetricKeys.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/network/metrics/OfferMetricKeys;", "", "<init>", "()V", "OperationAcceptSchedulingOffer", "", "OperationRejectSchedulingOffer", "OperationRecordOfferInterest", "OperationGetOfferGroups", "OperationGetOffersForProvider", "OperationSetEligibleServiceArea", "OperationValidateChallenge", OfferMetricKeys.SchedulingOptions, "ReceivedTabCount", "OperationGetOfferRequestHistory", "OperationGetOfferDetails", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OfferMetricKeys {
    public static final int $stable = 0;
    public static final OfferMetricKeys INSTANCE = new OfferMetricKeys();
    public static final String OperationAcceptSchedulingOffer = "Operation_Accept_ScheduleOffer";
    public static final String OperationGetOfferDetails = "Operation_GetOfferDetails";
    public static final String OperationGetOfferGroups = "Operation_GetOfferGroups";
    public static final String OperationGetOfferRequestHistory = "Operation_GetOfferRequestHistory";
    public static final String OperationGetOffersForProvider = "Get_Scheduleoffersforprovider";
    public static final String OperationRecordOfferInterest = "Operation_RecordInterest_ScheduleOffer";
    public static final String OperationRejectSchedulingOffer = "Operation_Reject_ScheduleOffer";
    public static final String OperationSetEligibleServiceArea = "Operation_SetEligibleServiceArea";
    public static final String OperationValidateChallenge = "Operation_Validate_Challenge";
    public static final String ReceivedTabCount = "TabsReceived";
    public static final String SchedulingOptions = "SchedulingOptions";

    private OfferMetricKeys() {
    }
}
