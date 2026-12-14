package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.manualconfirm;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.models.VehicleData;
import com.amazon.rabbit.android.dvic.presentation.certifyrepairs.model.IssueItem;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualConfirmContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmContract;", "", "transporterId", "", "issues", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/model/IssueItem;", "Lkotlin/collections/ArrayList;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "recertifyError", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Lcom/amazon/rabbit/android/dvic/models/VehicleData;Ljava/lang/String;)V", "getTransporterId", "()Ljava/lang/String;", "getIssues", "()Ljava/util/ArrayList;", "getVehicleData", "()Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "getRecertifyError", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManualConfirmContract {
    public static final int $stable = 8;
    private final ArrayList<IssueItem> issues;
    private final String recertifyError;
    private final String transporterId;
    private final VehicleData vehicleData;

    public ManualConfirmContract(String transporterId, ArrayList<IssueItem> issues, VehicleData vehicleData, String str) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(issues, "issues");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        this.transporterId = transporterId;
        this.issues = issues;
        this.vehicleData = vehicleData;
        this.recertifyError = str;
    }

    public /* synthetic */ ManualConfirmContract(String str, ArrayList arrayList, VehicleData vehicleData, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, arrayList, vehicleData, (i2 & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManualConfirmContract copy$default(ManualConfirmContract manualConfirmContract, String str, ArrayList arrayList, VehicleData vehicleData, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manualConfirmContract.transporterId;
        }
        if ((i2 & 2) != 0) {
            arrayList = manualConfirmContract.issues;
        }
        if ((i2 & 4) != 0) {
            vehicleData = manualConfirmContract.vehicleData;
        }
        if ((i2 & 8) != 0) {
            str2 = manualConfirmContract.recertifyError;
        }
        return manualConfirmContract.copy(str, arrayList, vehicleData, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    public final ArrayList<IssueItem> component2() {
        return this.issues;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRecertifyError() {
        return this.recertifyError;
    }

    public final ManualConfirmContract copy(String transporterId, ArrayList<IssueItem> issues, VehicleData vehicleData, String recertifyError) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(issues, "issues");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        return new ManualConfirmContract(transporterId, issues, vehicleData, recertifyError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualConfirmContract)) {
            return false;
        }
        ManualConfirmContract manualConfirmContract = (ManualConfirmContract) other;
        return Intrinsics.areEqual(this.transporterId, manualConfirmContract.transporterId) && Intrinsics.areEqual(this.issues, manualConfirmContract.issues) && Intrinsics.areEqual(this.vehicleData, manualConfirmContract.vehicleData) && Intrinsics.areEqual(this.recertifyError, manualConfirmContract.recertifyError);
    }

    public final ArrayList<IssueItem> getIssues() {
        return this.issues;
    }

    public final String getRecertifyError() {
        return this.recertifyError;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    public int hashCode() {
        int iHashCode = (this.vehicleData.hashCode() + DescriptorProtos$$ExternalSyntheticOutline0.m(this.issues, this.transporterId.hashCode() * 31, 31)) * 31;
        String str = this.recertifyError;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ManualConfirmContract(transporterId=" + this.transporterId + ", issues=" + this.issues + ", vehicleData=" + this.vehicleData + ", recertifyError=" + this.recertifyError + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
