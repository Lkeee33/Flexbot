package com.amazon.rabbit.android.guidance;

import kotlin.Metadata;

/* JADX INFO: compiled from: DriverGuidanceExecutorFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\n"}, d2 = {"GUIDANCE_WORKFLOW_TYPE", "", "STATE_MACHINE_NAME", "STATE_MACHINE_INPUT", "STATE_MACHINE_FILE", "ACCESS_CODE_AVAILABLE", "DELIVERY_NOTE_AVAILABLE", "CAROUSEL_GUIDANCE_STATE_MACHINES_NAMES", "", "[Ljava/lang/String;", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DriverGuidanceExecutorFragmentKt {
    public static final String ACCESS_CODE_AVAILABLE = "accessCodeAvailable";
    private static final String[] CAROUSEL_GUIDANCE_STATE_MACHINES_NAMES = {DriverGuidanceConstants.UNABLE_TO_DELIVER_GUIDANCE_STATE_MACHINE_NAME, DriverGuidanceConstants.GEOFENCE_GUIDANCE_STATE_MACHINE_NAME, DriverGuidanceConstants.HIGH_VOLUME_STOP_PICKUP_GUIDANCE_STATE_MACHINE_NAME, DriverGuidanceConstants.LOADING_VEHICLE_GUIDANCE_GSF_DP_FIRST_PACKAGE_SCAN_STATE_MACHINE_NAME, DriverGuidanceConstants.LOADING_VEHICLE_GUIDANCE_STATE_MACHINE_NAME, DriverGuidanceConstants.LOCAL_RUSH_RETAIL_PICKUP_GUIDANCE_STATE_MACHINE_NAME, DriverGuidanceConstants.LOCAL_RUSH_RETAIL_RETURN_GUIDANCE_STATE_MACHINE_NAME, DriverGuidanceConstants.STOP_ARRIVAL_GUIDANCE_STATE_MACHINE_NAME};
    public static final String DELIVERY_NOTE_AVAILABLE = "deliveryNoteAvailable";
    public static final String GUIDANCE_WORKFLOW_TYPE = "guidanceWorkflowType";
    public static final String STATE_MACHINE_FILE = "stateMachineFile";
    public static final String STATE_MACHINE_INPUT = "stateMachineInput";
    public static final String STATE_MACHINE_NAME = "stateMachineName";
}
