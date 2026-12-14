package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.models.VehicleData;
import com.amazon.rabbit.android.dvic.presentation.certifyrepairs.model.IssueItem;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CertifyRepairsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/taskhandler/CertifyRepairsTaskHandlerContract;", "", "transporterId", "", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "issues", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/model/IssueItem;", "Lkotlin/collections/ArrayList;", "recertifyError", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/VehicleData;Ljava/util/ArrayList;Ljava/lang/String;)V", "getTransporterId", "()Ljava/lang/String;", "getVehicleData", "()Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "getIssues", "()Ljava/util/ArrayList;", "getRecertifyError", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CertifyRepairsTaskHandlerContract {
    public static final int $stable = 8;
    private final ArrayList<IssueItem> issues;
    private final String recertifyError;
    private final String transporterId;
    private final VehicleData vehicleData;

    public CertifyRepairsTaskHandlerContract(String transporterId, VehicleData vehicleData, ArrayList<IssueItem> issues, String str) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(issues, "issues");
        this.transporterId = transporterId;
        this.vehicleData = vehicleData;
        this.issues = issues;
        this.recertifyError = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CertifyRepairsTaskHandlerContract copy$default(CertifyRepairsTaskHandlerContract certifyRepairsTaskHandlerContract, String str, VehicleData vehicleData, ArrayList arrayList, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = certifyRepairsTaskHandlerContract.transporterId;
        }
        if ((i2 & 2) != 0) {
            vehicleData = certifyRepairsTaskHandlerContract.vehicleData;
        }
        if ((i2 & 4) != 0) {
            arrayList = certifyRepairsTaskHandlerContract.issues;
        }
        if ((i2 & 8) != 0) {
            str2 = certifyRepairsTaskHandlerContract.recertifyError;
        }
        return certifyRepairsTaskHandlerContract.copy(str, vehicleData, arrayList, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    public final ArrayList<IssueItem> component3() {
        return this.issues;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRecertifyError() {
        return this.recertifyError;
    }

    public final CertifyRepairsTaskHandlerContract copy(String transporterId, VehicleData vehicleData, ArrayList<IssueItem> issues, String recertifyError) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Intrinsics.checkNotNullParameter(issues, "issues");
        return new CertifyRepairsTaskHandlerContract(transporterId, vehicleData, issues, recertifyError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertifyRepairsTaskHandlerContract)) {
            return false;
        }
        CertifyRepairsTaskHandlerContract certifyRepairsTaskHandlerContract = (CertifyRepairsTaskHandlerContract) other;
        return Intrinsics.areEqual(this.transporterId, certifyRepairsTaskHandlerContract.transporterId) && Intrinsics.areEqual(this.vehicleData, certifyRepairsTaskHandlerContract.vehicleData) && Intrinsics.areEqual(this.issues, certifyRepairsTaskHandlerContract.issues) && Intrinsics.areEqual(this.recertifyError, certifyRepairsTaskHandlerContract.recertifyError);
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
        int iM = DescriptorProtos$$ExternalSyntheticOutline0.m(this.issues, (this.vehicleData.hashCode() + (this.transporterId.hashCode() * 31)) * 31, 31);
        String str = this.recertifyError;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CertifyRepairsTaskHandlerContract(transporterId=" + this.transporterId + ", vehicleData=" + this.vehicleData + ", issues=" + this.issues + ", recertifyError=" + this.recertifyError + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
