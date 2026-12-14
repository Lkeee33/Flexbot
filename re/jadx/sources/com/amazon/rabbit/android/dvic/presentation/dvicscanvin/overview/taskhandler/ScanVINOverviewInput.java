package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanVINOverviewTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/taskhandler/ScanVINOverviewInput;", "", "transporterId", "", "rescanError", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/taskhandler/RescanError;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/taskhandler/RescanError;)V", "getTransporterId", "()Ljava/lang/String;", "getRescanError", "()Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/taskhandler/RescanError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanVINOverviewInput {
    public static final int $stable = 0;
    private final RescanError rescanError;
    private final String transporterId;

    public ScanVINOverviewInput(String transporterId, RescanError rescanError) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.transporterId = transporterId;
        this.rescanError = rescanError;
    }

    public static /* synthetic */ ScanVINOverviewInput copy$default(ScanVINOverviewInput scanVINOverviewInput, String str, RescanError rescanError, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanVINOverviewInput.transporterId;
        }
        if ((i2 & 2) != 0) {
            rescanError = scanVINOverviewInput.rescanError;
        }
        return scanVINOverviewInput.copy(str, rescanError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RescanError getRescanError() {
        return this.rescanError;
    }

    public final ScanVINOverviewInput copy(String transporterId, RescanError rescanError) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        return new ScanVINOverviewInput(transporterId, rescanError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanVINOverviewInput)) {
            return false;
        }
        ScanVINOverviewInput scanVINOverviewInput = (ScanVINOverviewInput) other;
        return Intrinsics.areEqual(this.transporterId, scanVINOverviewInput.transporterId) && Intrinsics.areEqual(this.rescanError, scanVINOverviewInput.rescanError);
    }

    public final RescanError getRescanError() {
        return this.rescanError;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        int iHashCode = this.transporterId.hashCode() * 31;
        RescanError rescanError = this.rescanError;
        return iHashCode + (rescanError == null ? 0 : rescanError.hashCode());
    }

    public String toString() {
        return "ScanVINOverviewInput(transporterId=" + this.transporterId + ", rescanError=" + this.rescanError + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
