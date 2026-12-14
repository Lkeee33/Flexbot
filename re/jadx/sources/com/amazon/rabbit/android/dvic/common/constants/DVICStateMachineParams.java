package com.amazon.rabbit.android.dvic.common.constants;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: DVICStateMachineParams.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/constants/DVICStateMachineParams;", "", "<init>", "()V", "WORKFLOW_TYPE", "", JourneyIdentitySnapshotProvider.KEY_TRANSPORTER_ID, "SESSION_ID", "SESSION_CHANGED", "RESCAN_ERROR_TYPE", "VIN", "SCAN_TIMESTAMP", "CERTIFY_REPAIRS_TIMESTAMP", "INSPECTION_START_TIMESTAMP", "INSPECTION_END_TIMESTAMP", "IDEMPOTENCE_ID", "DEPENDENT_INSPECTION_IDS", "PARKING_BRAKE_INSPECTION_FLAG", "LOCALE", "STATION_LAUNCH_OPTION", "VEHICLE_DATA", "D2V_LINK_ID", "TRIGGER_TYPE", "PRE_ROUTE_DOCUMENT_COMPLIANCE_CHECK_ENABLED", "RETRIEVE_DVIC_STATUS_REQUEST_TOPIC", "CHECK_VEHICLE_STATUS_REQUEST_TOPIC", "SUBMIT_REPAIR_CERTIFICATION_REQUEST_TOPIC", "SUBMIT_PRE_TRIP_VEHICLE_INSPECTION_REQUEST_TOPIC", "FETCH_POST_TRIP_CHECKLIST_REQUEST_TOPIC", "SUBMIT_POST_TRIP_VEHICLE_INSPECTION_REQUEST_TOPIC", "GET_VEHICLE_STATUS_REQUEST_TOPIC", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DVICStateMachineParams {
    public static final int $stable = 0;
    public static final String CERTIFY_REPAIRS_TIMESTAMP = "certificationTimestamp";
    public static final String CHECK_VEHICLE_STATUS_REQUEST_TOPIC = "CheckVehicleStatusRequestTopic";
    public static final String D2V_LINK_ID = "driverToVehicleLinkId";
    public static final String DEPENDENT_INSPECTION_IDS = "dependentInspectionIds";
    public static final String FETCH_POST_TRIP_CHECKLIST_REQUEST_TOPIC = "FetchPostTripInspectionChecklistRequestTopic";
    public static final String GET_VEHICLE_STATUS_REQUEST_TOPIC = "GetVehicleStatusRequestTopic";
    public static final String IDEMPOTENCE_ID = "idempotenceId";
    public static final String INSPECTION_END_TIMESTAMP = "inspectionEndTimestamp";
    public static final String INSPECTION_START_TIMESTAMP = "inspectionStartTimestamp";
    public static final DVICStateMachineParams INSTANCE = new DVICStateMachineParams();
    public static final String LOCALE = "locale";
    public static final String PARKING_BRAKE_INSPECTION_FLAG = "parkingBrakeInspectionFlag";
    public static final String PRE_ROUTE_DOCUMENT_COMPLIANCE_CHECK_ENABLED = "preRouteDocumentComplianceCheckEnabled";
    public static final String RESCAN_ERROR_TYPE = "rescanErrorType";
    public static final String RETRIEVE_DVIC_STATUS_REQUEST_TOPIC = "RetrieveDVICStatusRequestTopic";
    public static final String SCAN_TIMESTAMP = "scanTimestamp";
    public static final String SESSION_CHANGED = "sessionChanged";
    public static final String SESSION_ID = "sessionId";
    public static final String STATION_LAUNCH_OPTION = "stationLaunchOption";
    public static final String SUBMIT_POST_TRIP_VEHICLE_INSPECTION_REQUEST_TOPIC = "SubmitPostTripVehicleInspectionRequestTopic";
    public static final String SUBMIT_PRE_TRIP_VEHICLE_INSPECTION_REQUEST_TOPIC = "SubmitPreTripVehicleInspectionRequestTopic";
    public static final String SUBMIT_REPAIR_CERTIFICATION_REQUEST_TOPIC = "SubmitRepairCertificationRequestTopic";
    public static final String TRANSPORTER_ID = "transporterId";
    public static final String TRIGGER_TYPE = "triggerType";
    public static final String VEHICLE_DATA = "vehicleData";
    public static final String VIN = "vin";
    public static final String WORKFLOW_TYPE = "workflowType";

    private DVICStateMachineParams() {
    }
}
