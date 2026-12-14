package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.scanvin;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICScanVINContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINContract;", "", "resources", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/ScanVINResources;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/ScanVINResources;)V", "getResources$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/ScanVINResources;", "component1", "component1$RabbitDriverToVehicle_Android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DVICScanVINContract {
    public static final int $stable = 0;
    private final ScanVINResources resources;

    /* JADX WARN: Multi-variable type inference failed */
    public DVICScanVINContract() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DVICScanVINContract(ScanVINResources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
    }

    public /* synthetic */ DVICScanVINContract(ScanVINResources scanVINResources, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new ScanVINResources(null, null, 3, null) : scanVINResources);
    }

    public static /* synthetic */ DVICScanVINContract copy$default(DVICScanVINContract dVICScanVINContract, ScanVINResources scanVINResources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanVINResources = dVICScanVINContract.resources;
        }
        return dVICScanVINContract.copy(scanVINResources);
    }

    /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final ScanVINResources getResources() {
        return this.resources;
    }

    public final DVICScanVINContract copy(ScanVINResources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new DVICScanVINContract(resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DVICScanVINContract) && Intrinsics.areEqual(this.resources, ((DVICScanVINContract) other).resources);
    }

    public final ScanVINResources getResources$RabbitDriverToVehicle_Android_release() {
        return this.resources;
    }

    public int hashCode() {
        return this.resources.hashCode();
    }

    public String toString() {
        return "DVICScanVINContract(resources=" + this.resources + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
