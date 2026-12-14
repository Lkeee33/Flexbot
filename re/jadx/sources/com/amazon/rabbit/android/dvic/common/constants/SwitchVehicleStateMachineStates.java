package com.amazon.rabbit.android.dvic.common.constants;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchVehicleStateMachineStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/constants/SwitchVehicleStateMachineStates;", "", "<init>", "()V", "FETCH_POST_TRIP_INSPECTION_CHECKLIST", "", "VEHICLE_INSPECTION", "SUBMIT_POST_TRIP_VEHICLE_INSPECTION", "RETRIEVE_PRE_TRIP_DVIC_STATUS", "DRIVER_SCAN_VIN", "CHECK_VEHICLE_STATUS", "DRIVER_CERTIFY_VEHICLE_REPAIR", "SUBMIT_REPAIR_CERTIFICATION", "PRE_TRIP_VEHICLE_INSPECTION", "SUBMIT_PRE_TRIP_VEHICLE_INSPECTION", "PAPER_INSPECTION", "END_IN_PAPER_INSPECTION", "END_IN_FAILURE", "END_IN_SUCCESS", "END_FOR_PRE_TRIP_DVIC_NOT_NEEDED", "END_IN_REQUEST_FAILURE_WITHOUT_PAPER_INSPECTION", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SwitchVehicleStateMachineStates {
    public static final int $stable = 0;
    public static final String CHECK_VEHICLE_STATUS = "CheckVehicleStatus";
    public static final String DRIVER_CERTIFY_VEHICLE_REPAIR = "DriverCertifyVehicleRepair";
    public static final String DRIVER_SCAN_VIN = "DriverScanVIN";
    public static final String END_FOR_PRE_TRIP_DVIC_NOT_NEEDED = "EndForPreTripDVICNotNeeded";
    public static final String END_IN_FAILURE = "EndInFailure";
    public static final String END_IN_PAPER_INSPECTION = "EndInPaperInspection";
    public static final String END_IN_REQUEST_FAILURE_WITHOUT_PAPER_INSPECTION = "EndInRequestFailureWithoutPaperInspection";
    public static final String END_IN_SUCCESS = "EndInSuccess";
    public static final String FETCH_POST_TRIP_INSPECTION_CHECKLIST = "FetchPostTripInspectionChecklist";
    public static final SwitchVehicleStateMachineStates INSTANCE = new SwitchVehicleStateMachineStates();
    public static final String PAPER_INSPECTION = "PaperInspection";
    public static final String PRE_TRIP_VEHICLE_INSPECTION = "PreTripVehicleInspection";
    public static final String RETRIEVE_PRE_TRIP_DVIC_STATUS = "RetrievePreTripDVICStatus";
    public static final String SUBMIT_POST_TRIP_VEHICLE_INSPECTION = "SubmitPostTripVehicleInspection";
    public static final String SUBMIT_PRE_TRIP_VEHICLE_INSPECTION = "SubmitPreTripVehicleInspection";
    public static final String SUBMIT_REPAIR_CERTIFICATION = "SubmitRepairCertification";
    public static final String VEHICLE_INSPECTION = "VehicleInspection";

    private SwitchVehicleStateMachineStates() {
    }
}
