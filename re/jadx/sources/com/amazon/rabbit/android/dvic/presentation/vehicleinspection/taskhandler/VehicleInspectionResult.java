package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionReport;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTemplate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleInspectionTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJl\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/taskhandler/VehicleInspectionResult;", "", "taskStatus", "", "inspectionReport", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionReport;", "inspectionTemplate", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "error", "inspectionStartTimestamp", "inspectionEndTimestamp", "restartMode", DVICStateMachineParams.PARKING_BRAKE_INSPECTION_FLAG, "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionReport;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getTaskStatus", "()Ljava/lang/String;", "getInspectionReport", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionReport;", "getInspectionTemplate", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "getError", "getInspectionStartTimestamp", "getInspectionEndTimestamp", "getRestartMode", "getParkingBrakeInspectionFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionReport;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/taskhandler/VehicleInspectionResult;", "equals", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleInspectionResult {
    public static final int $stable = 8;
    private final String error;
    private final String inspectionEndTimestamp;
    private final InspectionReport inspectionReport;
    private final String inspectionStartTimestamp;
    private final InspectionTemplate inspectionTemplate;
    private final Boolean parkingBrakeInspectionFlag;
    private final String restartMode;
    private final String taskStatus;

    public VehicleInspectionResult(String taskStatus, InspectionReport inspectionReport, InspectionTemplate inspectionTemplate, String str, String str2, String str3, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        this.taskStatus = taskStatus;
        this.inspectionReport = inspectionReport;
        this.inspectionTemplate = inspectionTemplate;
        this.error = str;
        this.inspectionStartTimestamp = str2;
        this.inspectionEndTimestamp = str3;
        this.restartMode = str4;
        this.parkingBrakeInspectionFlag = bool;
    }

    public /* synthetic */ VehicleInspectionResult(String str, InspectionReport inspectionReport, InspectionTemplate inspectionTemplate, String str2, String str3, String str4, String str5, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, inspectionReport, inspectionTemplate, str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ VehicleInspectionResult copy$default(VehicleInspectionResult vehicleInspectionResult, String str, InspectionReport inspectionReport, InspectionTemplate inspectionTemplate, String str2, String str3, String str4, String str5, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = vehicleInspectionResult.taskStatus;
        }
        if ((i2 & 2) != 0) {
            inspectionReport = vehicleInspectionResult.inspectionReport;
        }
        if ((i2 & 4) != 0) {
            inspectionTemplate = vehicleInspectionResult.inspectionTemplate;
        }
        if ((i2 & 8) != 0) {
            str2 = vehicleInspectionResult.error;
        }
        if ((i2 & 16) != 0) {
            str3 = vehicleInspectionResult.inspectionStartTimestamp;
        }
        if ((i2 & 32) != 0) {
            str4 = vehicleInspectionResult.inspectionEndTimestamp;
        }
        if ((i2 & 64) != 0) {
            str5 = vehicleInspectionResult.restartMode;
        }
        if ((i2 & 128) != 0) {
            bool = vehicleInspectionResult.parkingBrakeInspectionFlag;
        }
        String str6 = str5;
        Boolean bool2 = bool;
        String str7 = str3;
        String str8 = str4;
        return vehicleInspectionResult.copy(str, inspectionReport, inspectionTemplate, str2, str7, str8, str6, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InspectionReport getInspectionReport() {
        return this.inspectionReport;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInspectionStartTimestamp() {
        return this.inspectionStartTimestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInspectionEndTimestamp() {
        return this.inspectionEndTimestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRestartMode() {
        return this.restartMode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getParkingBrakeInspectionFlag() {
        return this.parkingBrakeInspectionFlag;
    }

    public final VehicleInspectionResult copy(String taskStatus, InspectionReport inspectionReport, InspectionTemplate inspectionTemplate, String error, String inspectionStartTimestamp, String inspectionEndTimestamp, String restartMode, Boolean parkingBrakeInspectionFlag) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        return new VehicleInspectionResult(taskStatus, inspectionReport, inspectionTemplate, error, inspectionStartTimestamp, inspectionEndTimestamp, restartMode, parkingBrakeInspectionFlag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleInspectionResult)) {
            return false;
        }
        VehicleInspectionResult vehicleInspectionResult = (VehicleInspectionResult) other;
        return Intrinsics.areEqual(this.taskStatus, vehicleInspectionResult.taskStatus) && Intrinsics.areEqual(this.inspectionReport, vehicleInspectionResult.inspectionReport) && Intrinsics.areEqual(this.inspectionTemplate, vehicleInspectionResult.inspectionTemplate) && Intrinsics.areEqual(this.error, vehicleInspectionResult.error) && Intrinsics.areEqual(this.inspectionStartTimestamp, vehicleInspectionResult.inspectionStartTimestamp) && Intrinsics.areEqual(this.inspectionEndTimestamp, vehicleInspectionResult.inspectionEndTimestamp) && Intrinsics.areEqual(this.restartMode, vehicleInspectionResult.restartMode) && Intrinsics.areEqual(this.parkingBrakeInspectionFlag, vehicleInspectionResult.parkingBrakeInspectionFlag);
    }

    public final String getError() {
        return this.error;
    }

    public final String getInspectionEndTimestamp() {
        return this.inspectionEndTimestamp;
    }

    public final InspectionReport getInspectionReport() {
        return this.inspectionReport;
    }

    public final String getInspectionStartTimestamp() {
        return this.inspectionStartTimestamp;
    }

    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
    }

    public final Boolean getParkingBrakeInspectionFlag() {
        return this.parkingBrakeInspectionFlag;
    }

    public final String getRestartMode() {
        return this.restartMode;
    }

    public final String getTaskStatus() {
        return this.taskStatus;
    }

    public int hashCode() {
        int iHashCode = this.taskStatus.hashCode() * 31;
        InspectionReport inspectionReport = this.inspectionReport;
        int iHashCode2 = (iHashCode + (inspectionReport == null ? 0 : inspectionReport.hashCode())) * 31;
        InspectionTemplate inspectionTemplate = this.inspectionTemplate;
        int iHashCode3 = (iHashCode2 + (inspectionTemplate == null ? 0 : inspectionTemplate.hashCode())) * 31;
        String str = this.error;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.inspectionStartTimestamp;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inspectionEndTimestamp;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.restartMode;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.parkingBrakeInspectionFlag;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        String str = this.taskStatus;
        InspectionReport inspectionReport = this.inspectionReport;
        InspectionTemplate inspectionTemplate = this.inspectionTemplate;
        String str2 = this.error;
        String str3 = this.inspectionStartTimestamp;
        String str4 = this.inspectionEndTimestamp;
        String str5 = this.restartMode;
        Boolean bool = this.parkingBrakeInspectionFlag;
        StringBuilder sb = new StringBuilder("VehicleInspectionResult(taskStatus=");
        sb.append(str);
        sb.append(", inspectionReport=");
        sb.append(inspectionReport);
        sb.append(", inspectionTemplate=");
        sb.append(inspectionTemplate);
        sb.append(", error=");
        sb.append(str2);
        sb.append(", inspectionStartTimestamp=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", inspectionEndTimestamp=", str4, ", restartMode=");
        sb.append(str5);
        sb.append(", parkingBrakeInspectionFlag=");
        sb.append(bool);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
