package com.amazon.rabbit.android.dvic.common.constants;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: DVICMessageTopics.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/constants/DVICMessageTopics;", "", "<init>", "()V", "GetDriverToVehicleStateTopicV1", "", "GetVehicleStatusTopicV1", "SubmitCheckInScannedVehicleTopicV1", "SubmitCheckInScannedVehicleTopicV2", "SubmitRepairCertificationTopicV1", "SubmitCheckInInspectionReportTopicV1", "SubmitCheckOutScannedVehicleTopicV1", "SubmitCheckOutInspectionReportTopicV1", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DVICMessageTopics {
    public static final int $stable = 0;
    public static final String GetDriverToVehicleStateTopicV1 = "DriverToVehicle.GetDriverToVehicleState.Request.v1";
    public static final String GetVehicleStatusTopicV1 = "DriverToVehicle.GetVehicleStatus.Request.v1";
    public static final DVICMessageTopics INSTANCE = new DVICMessageTopics();
    public static final String SubmitCheckInInspectionReportTopicV1 = "DriverToVehicle.SubmitCheckInInspectionReport.Request.v1";
    public static final String SubmitCheckInScannedVehicleTopicV1 = "DriverToVehicle.SubmitCheckInScannedVehicle.Request.v1";
    public static final String SubmitCheckInScannedVehicleTopicV2 = "DriverToVehicle.SubmitCheckInScannedVehicle.Request.v2";
    public static final String SubmitCheckOutInspectionReportTopicV1 = "DriverToVehicle.SubmitCheckOutInspectionReport.Request.v1";
    public static final String SubmitCheckOutScannedVehicleTopicV1 = "DriverToVehicle.SubmitCheckOutScannedVehicle.Request.v1";
    public static final String SubmitRepairCertificationTopicV1 = "DriverToVehicle.SubmitRepairCertification.Request.v1";

    private DVICMessageTopics() {
    }
}
