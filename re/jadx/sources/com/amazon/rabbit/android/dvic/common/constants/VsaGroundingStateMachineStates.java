package com.amazon.rabbit.android.dvic.common.constants;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: VsaGroundingStateMachineStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/constants/VsaGroundingStateMachineStates;", "", "<init>", "()V", "END_IN_VEHICLE_STATUS_CHECK_FAILURE", "", "END_IN_INTERNAL_FAILURE", "END_IN_SWITCH_VEHICLE", "END_IN_GO_OFF_DUTY", "END_IN_RETURN_TO_STATION", "END_IN_CANCEL", "CHECK_VEHICLE_STATUS", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VsaGroundingStateMachineStates {
    public static final int $stable = 0;
    public static final String CHECK_VEHICLE_STATUS = "CheckVehicleStatus";
    public static final String END_IN_CANCEL = "EndInCancel";
    public static final String END_IN_GO_OFF_DUTY = "EndInGoOffDuty";
    public static final String END_IN_INTERNAL_FAILURE = "EndInInternalFailure";
    public static final String END_IN_RETURN_TO_STATION = "EndInReturnToStation";
    public static final String END_IN_SWITCH_VEHICLE = "EndInSwitchVehicle";
    public static final String END_IN_VEHICLE_STATUS_CHECK_FAILURE = "EndInVehicleStatusCheckFailure";
    public static final VsaGroundingStateMachineStates INSTANCE = new VsaGroundingStateMachineStates();

    private VsaGroundingStateMachineStates() {
    }
}
