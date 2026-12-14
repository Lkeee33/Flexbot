package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.step;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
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

/* JADX INFO: compiled from: StepContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\t\u00108\u001a\u00020\u0011HÆ\u0003J\t\u00109\u001a\u00020\u0013HÆ\u0003J\t\u0010:\u001a\u00020\u0013HÆ\u0003J\t\u0010;\u001a\u00020\u0016HÆ\u0003J\u008f\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001J\u0014\u0010=\u001a\u00020\u00132\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\tHÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010*R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006A"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "", "inspectionTemplate", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "reinspectError", "", "locationIndex", "", "workflowType", "vin", DVICStateMachineParams.IDEMPOTENCE_ID, "transporterId", "serverFeatureGate", "Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "featureGate", "Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "preventBackPressToOverview", "", "isPreTrip", "inspectionStartMillis", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;Lcom/amazon/rabbit/android/dvic/models/VehicleData;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;Lcom/amazon/rabbit/android/dvic/business/FeatureGate;ZZJ)V", "getInspectionTemplate", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "getVehicleData", "()Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "getReinspectError", "()Ljava/lang/String;", "getLocationIndex", "()I", "getWorkflowType", "getVin", "getIdempotenceId", "getTransporterId", "getServerFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "getFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "getPreventBackPressToOverview", "()Z", "setPreventBackPressToOverview", "(Z)V", "getInspectionStartMillis", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StepContract {
    public static final int $stable = 8;
    private final FeatureGate featureGate;
    private final String idempotenceId;
    private final long inspectionStartMillis;
    private final InspectionTemplate inspectionTemplate;
    private final boolean isPreTrip;
    private final int locationIndex;
    private boolean preventBackPressToOverview;
    private final String reinspectError;
    private final ServerFeatureGate serverFeatureGate;
    private final String transporterId;
    private final VehicleData vehicleData;
    private final String vin;
    private final String workflowType;

    public StepContract(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, int i2, String str2, String vin, String idempotenceId, String transporterId, ServerFeatureGate serverFeatureGate, FeatureGate featureGate, boolean z2, boolean z3, long j2) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        this.inspectionTemplate = inspectionTemplate;
        this.vehicleData = vehicleData;
        this.reinspectError = str;
        this.locationIndex = i2;
        this.workflowType = str2;
        this.vin = vin;
        this.idempotenceId = idempotenceId;
        this.transporterId = transporterId;
        this.serverFeatureGate = serverFeatureGate;
        this.featureGate = featureGate;
        this.preventBackPressToOverview = z2;
        this.isPreTrip = z3;
        this.inspectionStartMillis = j2;
    }

    public /* synthetic */ StepContract(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String str, int i2, String str2, String str3, String str4, String str5, ServerFeatureGate serverFeatureGate, FeatureGate featureGate, boolean z2, boolean z3, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(inspectionTemplate, vehicleData, (i3 & 4) != 0 ? null : str, i2, str2, str3, str4, str5, serverFeatureGate, featureGate, z2, z3, j2);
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
    public final boolean getPreventBackPressToOverview() {
        return this.preventBackPressToOverview;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsPreTrip() {
        return this.isPreTrip;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getInspectionStartMillis() {
        return this.inspectionStartMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReinspectError() {
        return this.reinspectError;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLocationIndex() {
        return this.locationIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ServerFeatureGate getServerFeatureGate() {
        return this.serverFeatureGate;
    }

    public final StepContract copy(InspectionTemplate inspectionTemplate, VehicleData vehicleData, String reinspectError, int locationIndex, String workflowType, String vin, String idempotenceId, String transporterId, ServerFeatureGate serverFeatureGate, FeatureGate featureGate, boolean preventBackPressToOverview, boolean isPreTrip, long inspectionStartMillis) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        return new StepContract(inspectionTemplate, vehicleData, reinspectError, locationIndex, workflowType, vin, idempotenceId, transporterId, serverFeatureGate, featureGate, preventBackPressToOverview, isPreTrip, inspectionStartMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepContract)) {
            return false;
        }
        StepContract stepContract = (StepContract) other;
        return Intrinsics.areEqual(this.inspectionTemplate, stepContract.inspectionTemplate) && Intrinsics.areEqual(this.vehicleData, stepContract.vehicleData) && Intrinsics.areEqual(this.reinspectError, stepContract.reinspectError) && this.locationIndex == stepContract.locationIndex && Intrinsics.areEqual(this.workflowType, stepContract.workflowType) && Intrinsics.areEqual(this.vin, stepContract.vin) && Intrinsics.areEqual(this.idempotenceId, stepContract.idempotenceId) && Intrinsics.areEqual(this.transporterId, stepContract.transporterId) && Intrinsics.areEqual(this.serverFeatureGate, stepContract.serverFeatureGate) && Intrinsics.areEqual(this.featureGate, stepContract.featureGate) && this.preventBackPressToOverview == stepContract.preventBackPressToOverview && this.isPreTrip == stepContract.isPreTrip && this.inspectionStartMillis == stepContract.inspectionStartMillis;
    }

    public final FeatureGate getFeatureGate() {
        return this.featureGate;
    }

    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    public final long getInspectionStartMillis() {
        return this.inspectionStartMillis;
    }

    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
    }

    public final int getLocationIndex() {
        return this.locationIndex;
    }

    public final boolean getPreventBackPressToOverview() {
        return this.preventBackPressToOverview;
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
        String str = this.reinspectError;
        int iM = F$$ExternalSyntheticOutline0.m(this.locationIndex, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.workflowType;
        return Long.hashCode(this.inspectionStartMillis) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.featureGate.hashCode() + ((this.serverFeatureGate.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.vin), 31, this.idempotenceId), 31, this.transporterId)) * 31)) * 31, 31, this.preventBackPressToOverview), 31, this.isPreTrip);
    }

    public final boolean isPreTrip() {
        return this.isPreTrip;
    }

    public final void setPreventBackPressToOverview(boolean z2) {
        this.preventBackPressToOverview = z2;
    }

    public String toString() {
        InspectionTemplate inspectionTemplate = this.inspectionTemplate;
        VehicleData vehicleData = this.vehicleData;
        String str = this.reinspectError;
        int i2 = this.locationIndex;
        String str2 = this.workflowType;
        String str3 = this.vin;
        String str4 = this.idempotenceId;
        String str5 = this.transporterId;
        ServerFeatureGate serverFeatureGate = this.serverFeatureGate;
        FeatureGate featureGate = this.featureGate;
        boolean z2 = this.preventBackPressToOverview;
        boolean z3 = this.isPreTrip;
        long j2 = this.inspectionStartMillis;
        StringBuilder sb = new StringBuilder("StepContract(inspectionTemplate=");
        sb.append(inspectionTemplate);
        sb.append(", vehicleData=");
        sb.append(vehicleData);
        sb.append(", reinspectError=");
        F$$ExternalSyntheticOutline3.m(i2, str, ", locationIndex=", ", workflowType=", sb);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", vin=", str3, ", idempotenceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", transporterId=", str5, ", serverFeatureGate=");
        sb.append(serverFeatureGate);
        sb.append(", featureGate=");
        sb.append(featureGate);
        sb.append(", preventBackPressToOverview=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z2, ", isPreTrip=", z3, ", inspectionStartMillis=");
        return PendingValue$$ExternalSyntheticOutline0.m(j2, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
