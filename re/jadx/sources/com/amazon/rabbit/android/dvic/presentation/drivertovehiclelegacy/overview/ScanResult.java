package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverToVehicleLinkContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/ScanResult;", "", "status", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/LinkStatus;", "vin", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/LinkStatus;Ljava/lang/String;)V", "getStatus", "()Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/LinkStatus;", "getVin", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanResult {
    public static final int $stable = 0;
    private final LinkStatus status;
    private final String vin;

    public ScanResult(LinkStatus status, String vin) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(vin, "vin");
        this.status = status;
        this.vin = vin;
    }

    public /* synthetic */ ScanResult(LinkStatus linkStatus, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkStatus, (i2 & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ ScanResult copy$default(ScanResult scanResult, LinkStatus linkStatus, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            linkStatus = scanResult.status;
        }
        if ((i2 & 2) != 0) {
            str = scanResult.vin;
        }
        return scanResult.copy(linkStatus, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LinkStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    public final ScanResult copy(LinkStatus status, String vin) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(vin, "vin");
        return new ScanResult(status, vin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanResult)) {
            return false;
        }
        ScanResult scanResult = (ScanResult) other;
        return this.status == scanResult.status && Intrinsics.areEqual(this.vin, scanResult.vin);
    }

    public final LinkStatus getStatus() {
        return this.status;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        return this.vin.hashCode() + (this.status.hashCode() * 31);
    }

    public String toString() {
        return "ScanResult(status=" + this.status + ", vin=" + this.vin + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
