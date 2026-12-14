package com.amazon.rabbitjj.polaris.datamodel;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceModels.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbitjj/polaris/datamodel/DeviceServices;", "", "rtk", "Lcom/amazon/rabbitjj/polaris/datamodel/RtkService;", "<init>", "(Lcom/amazon/rabbitjj/polaris/datamodel/RtkService;)V", "getRtk", "()Lcom/amazon/rabbitjj/polaris/datamodel/RtkService;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceServices {
    private final RtkService rtk;

    public DeviceServices(RtkService rtkService) {
        this.rtk = rtkService;
    }

    public static /* synthetic */ DeviceServices copy$default(DeviceServices deviceServices, RtkService rtkService, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rtkService = deviceServices.rtk;
        }
        return deviceServices.copy(rtkService);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RtkService getRtk() {
        return this.rtk;
    }

    public final DeviceServices copy(RtkService rtk) {
        return new DeviceServices(rtk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeviceServices) && Intrinsics.areEqual(this.rtk, ((DeviceServices) other).rtk);
    }

    public final RtkService getRtk() {
        return this.rtk;
    }

    public int hashCode() {
        RtkService rtkService = this.rtk;
        if (rtkService == null) {
            return 0;
        }
        return rtkService.hashCode();
    }

    public String toString() {
        return "DeviceServices(rtk=" + this.rtk + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
