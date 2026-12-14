package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.summary;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.business.FeatureGate;
import com.amazon.rabbit.android.dvic.business.ServerFeatureGate;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.models.VehicleData;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTemplate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J]\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryContract;", "", "inspectionTemplate", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "workflowType", "", "vin", "reinspectError", DVICStateMachineParams.IDEMPOTENCE_ID, "featureGate", "Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "serverFeatureGate", "Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;Lcom/amazon/rabbit/android/dvic/models/VehicleData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/business/FeatureGate;Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;)V", "getInspectionTemplate", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "getVehicleData", "()Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "getWorkflowType", "()Ljava/lang/String;", "getVin", "getReinspectError", "getIdempotenceId", "getFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "getServerFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SummaryContract {
    public static final int $stable = 8;
    private final FeatureGate featureGate;
    private final String idempotenceId;
    private final InspectionTemplate inspectionTemplate;
    private final String reinspectError;
    private final ServerFeatureGate serverFeatureGate;
    private final VehicleData vehicleData;
    private final String vin;
    private final String workflowType;

    public SummaryContract(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, String vin, String str2, String idempotenceId, FeatureGate featureGate, ServerFeatureGate serverFeatureGate) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        this.inspectionTemplate = inspectionTemplate;
        this.vehicleData = vehicleData;
        this.workflowType = str;
        this.vin = vin;
        this.reinspectError = str2;
        this.idempotenceId = idempotenceId;
        this.featureGate = featureGate;
        this.serverFeatureGate = serverFeatureGate;
    }

    public /* synthetic */ SummaryContract(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, String str2, String str3, String str4, FeatureGate featureGate, ServerFeatureGate serverFeatureGate, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(inspectionTemplate, vehicleData, str, str2, (i2 & 16) != 0 ? null : str3, str4, featureGate, serverFeatureGate);
    }

    public static /* synthetic */ SummaryContract copy$default(SummaryContract summaryContract, InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, String str2, String str3, String str4, FeatureGate featureGate, ServerFeatureGate serverFeatureGate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inspectionTemplate = summaryContract.inspectionTemplate;
        }
        if ((i2 & 2) != 0) {
            vehicleData = summaryContract.vehicleData;
        }
        if ((i2 & 4) != 0) {
            str = summaryContract.workflowType;
        }
        if ((i2 & 8) != 0) {
            str2 = summaryContract.vin;
        }
        if ((i2 & 16) != 0) {
            str3 = summaryContract.reinspectError;
        }
        if ((i2 & 32) != 0) {
            str4 = summaryContract.idempotenceId;
        }
        if ((i2 & 64) != 0) {
            featureGate = summaryContract.featureGate;
        }
        if ((i2 & 128) != 0) {
            serverFeatureGate = summaryContract.serverFeatureGate;
        }
        FeatureGate featureGate2 = featureGate;
        ServerFeatureGate serverFeatureGate2 = serverFeatureGate;
        String str5 = str3;
        String str6 = str4;
        return summaryContract.copy(inspectionTemplate, vehicleData, str, str2, str5, str6, featureGate2, serverFeatureGate2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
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
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReinspectError() {
        return this.reinspectError;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FeatureGate getFeatureGate() {
        return this.featureGate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ServerFeatureGate getServerFeatureGate() {
        return this.serverFeatureGate;
    }

    public final SummaryContract copy(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String workflowType, String vin, String reinspectError, String idempotenceId, FeatureGate featureGate, ServerFeatureGate serverFeatureGate) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        return new SummaryContract(inspectionTemplate, vehicleData, workflowType, vin, reinspectError, idempotenceId, featureGate, serverFeatureGate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryContract)) {
            return false;
        }
        SummaryContract summaryContract = (SummaryContract) other;
        return Intrinsics.areEqual(this.inspectionTemplate, summaryContract.inspectionTemplate) && Intrinsics.areEqual(this.vehicleData, summaryContract.vehicleData) && Intrinsics.areEqual(this.workflowType, summaryContract.workflowType) && Intrinsics.areEqual(this.vin, summaryContract.vin) && Intrinsics.areEqual(this.reinspectError, summaryContract.reinspectError) && Intrinsics.areEqual(this.idempotenceId, summaryContract.idempotenceId) && Intrinsics.areEqual(this.featureGate, summaryContract.featureGate) && Intrinsics.areEqual(this.serverFeatureGate, summaryContract.serverFeatureGate);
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

    public final String getReinspectError() {
        return this.reinspectError;
    }

    public final ServerFeatureGate getServerFeatureGate() {
        return this.serverFeatureGate;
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
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.vin);
        String str2 = this.reinspectError;
        return this.serverFeatureGate.hashCode() + ((this.featureGate.hashCode() + c$$ExternalSyntheticOutline0.m((iM + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.idempotenceId)) * 31);
    }

    public String toString() {
        InspectionTemplate inspectionTemplate = this.inspectionTemplate;
        VehicleData vehicleData = this.vehicleData;
        String str = this.workflowType;
        String str2 = this.vin;
        String str3 = this.reinspectError;
        String str4 = this.idempotenceId;
        FeatureGate featureGate = this.featureGate;
        ServerFeatureGate serverFeatureGate = this.serverFeatureGate;
        StringBuilder sb = new StringBuilder("SummaryContract(inspectionTemplate=");
        sb.append(inspectionTemplate);
        sb.append(", vehicleData=");
        sb.append(vehicleData);
        sb.append(", workflowType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ", vin=", str2, ", reinspectError=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", idempotenceId=", str4, ", featureGate=");
        sb.append(featureGate);
        sb.append(", serverFeatureGate=");
        sb.append(serverFeatureGate);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
