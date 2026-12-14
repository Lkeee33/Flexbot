package com.amazon.rabbit.utrtelemetry.workflows;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RouteAssignmentTelemetryWorkflowType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/utrtelemetry/workflows/RouteAssignmentTelemetryWorkflowType;", "Lcom/amazon/rabbit/utrtelemetry/workflows/UTRWorkflowType;", "", "spanName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSpanName", "()Ljava/lang/String;", "ROUTE_SCAN_SUCCESS_TO_ROUTE_OVERVIEW", "ROUTE_SCAN_ITINERARY_UPDATE_REQUESTED", "ROUTE_SCAN_TO_PICKUP_UNBLOCKED", "PICKUP_UNBLOCKED_TO_ROUTE_OVERVIEW", "ROUTE_OVERVIEW_DATA_LOAD", "AUTO_ASSIGN_LOADING_SCREEN", "AUTO_ASSIGN_AWF_FETCHING_SCREEN", "AUTO_ASSIGN_AWF_FETCHING_DURATION", "AUTO_ASSIGN_WAIT_SCREEN", "AUTO_ASSIGN_ROUTE_READY_SCREEN", "AUTO_ASSIGN_CONFIRM_SCAN_SCREEN", "AUTO_ASSIGN_PACKAGE_LIST_SCREEN", "AUTO_ASSIGN_PACKAGE_SCAN_SCREEN", "AUTO_ASSIGN_YOU_ARE_ALL_SET_SCREEN", "RabbitUTRTelemetry-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RouteAssignmentTelemetryWorkflowType implements UTRWorkflowType {
    ROUTE_SCAN_SUCCESS_TO_ROUTE_OVERVIEW("route_scan_success_to_route_overview"),
    ROUTE_SCAN_ITINERARY_UPDATE_REQUESTED("route_scan_itinerary_update_requested"),
    ROUTE_SCAN_TO_PICKUP_UNBLOCKED("route_scan_to_pickup_unblocked"),
    PICKUP_UNBLOCKED_TO_ROUTE_OVERVIEW("pickup_unblocked_to_route_overview"),
    ROUTE_OVERVIEW_DATA_LOAD("route_overview_data_load"),
    AUTO_ASSIGN_LOADING_SCREEN("utr_autoAssign_loading_screen"),
    AUTO_ASSIGN_AWF_FETCHING_SCREEN("utr_autoAssign_awf_fetching_screen"),
    AUTO_ASSIGN_AWF_FETCHING_DURATION("utr_autoAssign_awf_fetching_duration"),
    AUTO_ASSIGN_WAIT_SCREEN("utr_autoAssign_wait_screen"),
    AUTO_ASSIGN_ROUTE_READY_SCREEN("utr_autoAssign_route_ready_screen"),
    AUTO_ASSIGN_CONFIRM_SCAN_SCREEN("utr_autoAssign_confirm_scan_screen"),
    AUTO_ASSIGN_PACKAGE_LIST_SCREEN("utr_autoAssign_package_list_screen"),
    AUTO_ASSIGN_PACKAGE_SCAN_SCREEN("utr_autoAssign_package_scan_screen"),
    AUTO_ASSIGN_YOU_ARE_ALL_SET_SCREEN("utr_autoAssign_you_are_all_set_screen");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String spanName;

    RouteAssignmentTelemetryWorkflowType(String str) {
        this.spanName = str;
    }

    public static EnumEntries<RouteAssignmentTelemetryWorkflowType> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.utrtelemetry.workflows.UTRWorkflowType
    public String getSpanName() {
        return this.spanName;
    }
}
