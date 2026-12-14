package com.amazon.rabbit.android.dvic.common.constants;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineBundleConstants.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/constants/StateMachineBundleConstants;", "", "<init>", "()V", "PRE_TRIP_DVIC_STATE_MACHINE_NAME", "", "PRE_TRIP_DVIC_STATE_MACHINE_NAME_V2", "POST_TRIP_DVIC_STATE_MACHINE_NAME", "POST_TRIP_DVIC_STATE_MACHINE_NAME_V2", "SWITCH_VEHICLE_STATE_MACHINE_NAME", "SWITCH_VEHICLE_STATE_MACHINE_NAME_V2", "VSA_GROUNDING_STATE_MACHINE_NAME", "D2V_STATE_MACHINE_NAME", "VEHICLE_INSPECTION_STATE_MACHINE_NAME", "SCAN_VIN_STATE_MACHINE_NAME", "MANUALLY_ENTER_VIN_STATE_MACHINE_NAME", "CERTIFY_REPAIRS_STATE_MACHINE_NAME", "SCAN_VIN_STATE_MACHINE_ASPECTS", "VSA_GROUNDING_STATE_MACHINE_ASPECTS", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StateMachineBundleConstants {
    public static final int $stable = 0;
    public static final String CERTIFY_REPAIRS_STATE_MACHINE_NAME = "CertifyRepairsWorkflowStateMachine";
    public static final String D2V_STATE_MACHINE_NAME = "D2V State Machine";
    public static final StateMachineBundleConstants INSTANCE = new StateMachineBundleConstants();
    public static final String MANUALLY_ENTER_VIN_STATE_MACHINE_NAME = "ManuallyEnterVINStateMachine";
    public static final String POST_TRIP_DVIC_STATE_MACHINE_NAME = "PostTripDVICWorkflowStateMachine";
    public static final String POST_TRIP_DVIC_STATE_MACHINE_NAME_V2 = "PostTripDVICWorkflowStateMachineV2";
    public static final String PRE_TRIP_DVIC_STATE_MACHINE_NAME = "PreTripDVICWorkflowStateMachine";
    public static final String PRE_TRIP_DVIC_STATE_MACHINE_NAME_V2 = "PreTripDVICWorkflowStateMachineV2";
    public static final String SCAN_VIN_STATE_MACHINE_ASPECTS = "ScanVINWorkflowStateMachineAspects";
    public static final String SCAN_VIN_STATE_MACHINE_NAME = "ScanVINWorkflowStateMachine";
    public static final String SWITCH_VEHICLE_STATE_MACHINE_NAME = "SwitchVehicleWorkflowStateMachine";
    public static final String SWITCH_VEHICLE_STATE_MACHINE_NAME_V2 = "SwitchVehicleWorkflowStateMachineV2";
    public static final String VEHICLE_INSPECTION_STATE_MACHINE_NAME = "VehicleInspectionWorkflowStateMachine";
    public static final String VSA_GROUNDING_STATE_MACHINE_ASPECTS = "VsaGroundingWorkflowStateMachineAspects";
    public static final String VSA_GROUNDING_STATE_MACHINE_NAME = "VsaGroundingWorkflowStateMachine";

    private StateMachineBundleConstants() {
    }
}
