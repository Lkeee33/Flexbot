package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.scanvin.taskhandler;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICScanVINTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/taskhandler/DVICScanVINResult;", "", "taskStatus", "", "error", "vin", "scanTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTaskStatus", "()Ljava/lang/String;", "getError", "getVin", "getScanTimestamp", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DVICScanVINResult {
    public static final int $stable = 0;
    private final String error;
    private final String scanTimestamp;
    private final String taskStatus;
    private final String vin;

    public DVICScanVINResult(String taskStatus, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        this.taskStatus = taskStatus;
        this.error = str;
        this.vin = str2;
        this.scanTimestamp = str3;
    }

    public /* synthetic */ DVICScanVINResult(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ DVICScanVINResult copy$default(DVICScanVINResult dVICScanVINResult, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dVICScanVINResult.taskStatus;
        }
        if ((i2 & 2) != 0) {
            str2 = dVICScanVINResult.error;
        }
        if ((i2 & 4) != 0) {
            str3 = dVICScanVINResult.vin;
        }
        if ((i2 & 8) != 0) {
            str4 = dVICScanVINResult.scanTimestamp;
        }
        return dVICScanVINResult.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScanTimestamp() {
        return this.scanTimestamp;
    }

    public final DVICScanVINResult copy(String taskStatus, String error, String vin, String scanTimestamp) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        return new DVICScanVINResult(taskStatus, error, vin, scanTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DVICScanVINResult)) {
            return false;
        }
        DVICScanVINResult dVICScanVINResult = (DVICScanVINResult) other;
        return Intrinsics.areEqual(this.taskStatus, dVICScanVINResult.taskStatus) && Intrinsics.areEqual(this.error, dVICScanVINResult.error) && Intrinsics.areEqual(this.vin, dVICScanVINResult.vin) && Intrinsics.areEqual(this.scanTimestamp, dVICScanVINResult.scanTimestamp);
    }

    public final String getError() {
        return this.error;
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
        String str = this.error;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vin;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scanTimestamp;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.taskStatus;
        String str2 = this.error;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("DVICScanVINResult(taskStatus=", str, ", error=", str2, ", vin="), this.vin, ", scanTimestamp=", this.scanTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
