package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.dvic.business.FeatureGate;
import com.amazon.rabbit.android.dvic.business.ServerFeatureGate;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.models.VehicleData;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTemplate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewSummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u000fHÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\u0085\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\fHÆ\u0001J\u0014\u00107\u001a\u00020\f2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020:HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u001f¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryContract;", "", "inspectionTemplate", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "workflowType", "", "reinspectError", "vin", DVICStateMachineParams.IDEMPOTENCE_ID, "isFromNewSummaryPage", "", "transporterId", "serverFeatureGate", "Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "featureGate", "Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", DVICStateMachineParams.PARKING_BRAKE_INSPECTION_FLAG, "isPreTrip", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;Lcom/amazon/rabbit/android/dvic/models/VehicleData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;Lcom/amazon/rabbit/android/dvic/business/FeatureGate;ZZ)V", "getInspectionTemplate", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "getVehicleData", "()Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "getWorkflowType", "()Ljava/lang/String;", "getReinspectError", "getVin", "getIdempotenceId", "()Z", "setFromNewSummaryPage", "(Z)V", "getTransporterId", "setTransporterId", "(Ljava/lang/String;)V", "getServerFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "getFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "getParkingBrakeInspectionFlag", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewSummaryContract {
    public static final int $stable = 8;
    private final FeatureGate featureGate;
    private final String idempotenceId;
    private final InspectionTemplate inspectionTemplate;
    private boolean isFromNewSummaryPage;
    private final boolean isPreTrip;
    private final boolean parkingBrakeInspectionFlag;
    private final String reinspectError;
    private final ServerFeatureGate serverFeatureGate;
    private String transporterId;
    private final VehicleData vehicleData;
    private final String vin;
    private final String workflowType;

    public NewSummaryContract(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, String str2, String vin, String idempotenceId, boolean z2, String transporterId, ServerFeatureGate serverFeatureGate, FeatureGate featureGate, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        this.inspectionTemplate = inspectionTemplate;
        this.vehicleData = vehicleData;
        this.workflowType = str;
        this.reinspectError = str2;
        this.vin = vin;
        this.idempotenceId = idempotenceId;
        this.isFromNewSummaryPage = z2;
        this.transporterId = transporterId;
        this.serverFeatureGate = serverFeatureGate;
        this.featureGate = featureGate;
        this.parkingBrakeInspectionFlag = z3;
        this.isPreTrip = z4;
    }

    public /* synthetic */ NewSummaryContract(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, String str2, String str3, String str4, boolean z2, String str5, ServerFeatureGate serverFeatureGate, FeatureGate featureGate, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(inspectionTemplate, vehicleData, str, (i2 & 8) != 0 ? null : str2, str3, str4, (i2 & 64) != 0 ? false : z2, str5, serverFeatureGate, featureGate, z3, z4);
    }

    public static /* synthetic */ NewSummaryContract copy$default(NewSummaryContract newSummaryContract, InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, String str2, String str3, String str4, boolean z2, String str5, ServerFeatureGate serverFeatureGate, FeatureGate featureGate, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inspectionTemplate = newSummaryContract.inspectionTemplate;
        }
        if ((i2 & 2) != 0) {
            vehicleData = newSummaryContract.vehicleData;
        }
        if ((i2 & 4) != 0) {
            str = newSummaryContract.workflowType;
        }
        if ((i2 & 8) != 0) {
            str2 = newSummaryContract.reinspectError;
        }
        if ((i2 & 16) != 0) {
            str3 = newSummaryContract.vin;
        }
        if ((i2 & 32) != 0) {
            str4 = newSummaryContract.idempotenceId;
        }
        if ((i2 & 64) != 0) {
            z2 = newSummaryContract.isFromNewSummaryPage;
        }
        if ((i2 & 128) != 0) {
            str5 = newSummaryContract.transporterId;
        }
        if ((i2 & 256) != 0) {
            serverFeatureGate = newSummaryContract.serverFeatureGate;
        }
        if ((i2 & 512) != 0) {
            featureGate = newSummaryContract.featureGate;
        }
        if ((i2 & 1024) != 0) {
            z3 = newSummaryContract.parkingBrakeInspectionFlag;
        }
        if ((i2 & 2048) != 0) {
            z4 = newSummaryContract.isPreTrip;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        ServerFeatureGate serverFeatureGate2 = serverFeatureGate;
        FeatureGate featureGate2 = featureGate;
        boolean z7 = z2;
        String str6 = str5;
        String str7 = str3;
        String str8 = str4;
        return newSummaryContract.copy(inspectionTemplate, vehicleData, str, str2, str7, str8, z7, str6, serverFeatureGate2, featureGate2, z5, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final FeatureGate getFeatureGate() {
        return this.featureGate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getParkingBrakeInspectionFlag() {
        return this.parkingBrakeInspectionFlag;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsPreTrip() {
        return this.isPreTrip;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReinspectError() {
        return this.reinspectError;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsFromNewSummaryPage() {
        return this.isFromNewSummaryPage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ServerFeatureGate getServerFeatureGate() {
        return this.serverFeatureGate;
    }

    public final NewSummaryContract copy(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String workflowType, String reinspectError, String vin, String idempotenceId, boolean isFromNewSummaryPage, String transporterId, ServerFeatureGate serverFeatureGate, FeatureGate featureGate, boolean parkingBrakeInspectionFlag, boolean isPreTrip) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        return new NewSummaryContract(inspectionTemplate, vehicleData, workflowType, reinspectError, vin, idempotenceId, isFromNewSummaryPage, transporterId, serverFeatureGate, featureGate, parkingBrakeInspectionFlag, isPreTrip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewSummaryContract)) {
            return false;
        }
        NewSummaryContract newSummaryContract = (NewSummaryContract) other;
        return Intrinsics.areEqual(this.inspectionTemplate, newSummaryContract.inspectionTemplate) && Intrinsics.areEqual(this.vehicleData, newSummaryContract.vehicleData) && Intrinsics.areEqual(this.workflowType, newSummaryContract.workflowType) && Intrinsics.areEqual(this.reinspectError, newSummaryContract.reinspectError) && Intrinsics.areEqual(this.vin, newSummaryContract.vin) && Intrinsics.areEqual(this.idempotenceId, newSummaryContract.idempotenceId) && this.isFromNewSummaryPage == newSummaryContract.isFromNewSummaryPage && Intrinsics.areEqual(this.transporterId, newSummaryContract.transporterId) && Intrinsics.areEqual(this.serverFeatureGate, newSummaryContract.serverFeatureGate) && Intrinsics.areEqual(this.featureGate, newSummaryContract.featureGate) && this.parkingBrakeInspectionFlag == newSummaryContract.parkingBrakeInspectionFlag && this.isPreTrip == newSummaryContract.isPreTrip;
    }

    public final FeatureGate getFeatureGate() {
        return this.featureGate;
    }

    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
    }

    public final boolean getParkingBrakeInspectionFlag() {
        return this.parkingBrakeInspectionFlag;
    }

    public final String getReinspectError() {
        return this.reinspectError;
    }

    public final ServerFeatureGate getServerFeatureGate() {
        return this.serverFeatureGate;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iHashCode = (this.vehicleData.hashCode() + (this.inspectionTemplate.hashCode() * 31)) * 31;
        String str = this.workflowType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reinspectError;
        return Boolean.hashCode(this.isPreTrip) + J$$ExternalSyntheticOutline0.m((this.featureGate.hashCode() + ((this.serverFeatureGate.hashCode() + c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.vin), 31, this.idempotenceId), 31, this.isFromNewSummaryPage), 31, this.transporterId)) * 31)) * 31, 31, this.parkingBrakeInspectionFlag);
    }

    public final boolean isFromNewSummaryPage() {
        return this.isFromNewSummaryPage;
    }

    public final boolean isPreTrip() {
        return this.isPreTrip;
    }

    public final void setFromNewSummaryPage(boolean z2) {
        this.isFromNewSummaryPage = z2;
    }

    public final void setTransporterId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transporterId = str;
    }

    public String toString() {
        InspectionTemplate inspectionTemplate = this.inspectionTemplate;
        VehicleData vehicleData = this.vehicleData;
        String str = this.workflowType;
        String str2 = this.reinspectError;
        String str3 = this.vin;
        String str4 = this.idempotenceId;
        boolean z2 = this.isFromNewSummaryPage;
        String str5 = this.transporterId;
        ServerFeatureGate serverFeatureGate = this.serverFeatureGate;
        FeatureGate featureGate = this.featureGate;
        boolean z3 = this.parkingBrakeInspectionFlag;
        boolean z4 = this.isPreTrip;
        StringBuilder sb = new StringBuilder("NewSummaryContract(inspectionTemplate=");
        sb.append(inspectionTemplate);
        sb.append(", vehicleData=");
        sb.append(vehicleData);
        sb.append(", workflowType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ", reinspectError=", str2, ", vin=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", idempotenceId=", str4, ", isFromNewSummaryPage=");
        CanvasKt$$ExternalSyntheticOutline0.m(", transporterId=", str5, ", serverFeatureGate=", sb, z2);
        sb.append(serverFeatureGate);
        sb.append(", featureGate=");
        sb.append(featureGate);
        sb.append(", parkingBrakeInspectionFlag=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sb, z3, ", isPreTrip=", z4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
