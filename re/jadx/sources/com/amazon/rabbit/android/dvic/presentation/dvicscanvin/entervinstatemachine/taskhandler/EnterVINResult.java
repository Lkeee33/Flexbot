package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.entervinstatemachine.taskhandler;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterVINStateMachineTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/taskhandler/EnterVINResult;", "", "taskStatus", "", "vin", "scanTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTaskStatus", "()Ljava/lang/String;", "getVin", "getScanTimestamp", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnterVINResult {
    public static final int $stable = 0;
    private final String scanTimestamp;
    private final String taskStatus;
    private final String vin;

    public EnterVINResult(String taskStatus, String str, String str2) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        this.taskStatus = taskStatus;
        this.vin = str;
        this.scanTimestamp = str2;
    }

    public /* synthetic */ EnterVINResult(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ EnterVINResult copy$default(EnterVINResult enterVINResult, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = enterVINResult.taskStatus;
        }
        if ((i2 & 2) != 0) {
            str2 = enterVINResult.vin;
        }
        if ((i2 & 4) != 0) {
            str3 = enterVINResult.scanTimestamp;
        }
        return enterVINResult.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScanTimestamp() {
        return this.scanTimestamp;
    }

    public final EnterVINResult copy(String taskStatus, String vin, String scanTimestamp) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        return new EnterVINResult(taskStatus, vin, scanTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterVINResult)) {
            return false;
        }
        EnterVINResult enterVINResult = (EnterVINResult) other;
        return Intrinsics.areEqual(this.taskStatus, enterVINResult.taskStatus) && Intrinsics.areEqual(this.vin, enterVINResult.vin) && Intrinsics.areEqual(this.scanTimestamp, enterVINResult.scanTimestamp);
    }

    public final String getScanTimestamp() {
        return this.scanTimestamp;
    }

    public final String getTaskStatus() {
        return this.taskStatus;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        int iHashCode = this.taskStatus.hashCode() * 31;
        String str = this.vin;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.scanTimestamp;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.taskStatus;
        String str2 = this.vin;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("EnterVINResult(taskStatus=", str, ", vin=", str2, ", scanTimestamp="), this.scanTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
