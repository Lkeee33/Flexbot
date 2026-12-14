package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.overview;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICMessageTopics;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverToVehicleLinkContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkContract;", "", "messageTopicName", "", "transporterId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessageTopicName$RabbitDriverToVehicle_Android_release", "()Ljava/lang/String;", "getTransporterId$RabbitDriverToVehicle_Android_release", "component1", "component1$RabbitDriverToVehicle_Android_release", "component2", "component2$RabbitDriverToVehicle_Android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverToVehicleLinkContract {
    public static final int $stable = 0;
    private final String messageTopicName;
    private final String transporterId;

    public DriverToVehicleLinkContract(String messageTopicName, String transporterId) {
        Intrinsics.checkNotNullParameter(messageTopicName, "messageTopicName");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.messageTopicName = messageTopicName;
        this.transporterId = transporterId;
    }

    public /* synthetic */ DriverToVehicleLinkContract(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? DVICMessageTopics.SubmitCheckInScannedVehicleTopicV1 : str, str2);
    }

    public static /* synthetic */ DriverToVehicleLinkContract copy$default(DriverToVehicleLinkContract driverToVehicleLinkContract, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = driverToVehicleLinkContract.messageTopicName;
        }
        if ((i2 & 2) != 0) {
            str2 = driverToVehicleLinkContract.transporterId;
        }
        return driverToVehicleLinkContract.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getMessageTopicName() {
        return this.messageTopicName;
    }

    /* JADX INFO: renamed from: component2$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    public final DriverToVehicleLinkContract copy(String messageTopicName, String transporterId) {
        Intrinsics.checkNotNullParameter(messageTopicName, "messageTopicName");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        return new DriverToVehicleLinkContract(messageTopicName, transporterId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverToVehicleLinkContract)) {
            return false;
        }
        DriverToVehicleLinkContract driverToVehicleLinkContract = (DriverToVehicleLinkContract) other;
        return Intrinsics.areEqual(this.messageTopicName, driverToVehicleLinkContract.messageTopicName) && Intrinsics.areEqual(this.transporterId, driverToVehicleLinkContract.transporterId);
    }

    public final String getMessageTopicName$RabbitDriverToVehicle_Android_release() {
        return this.messageTopicName;
    }

    public final String getTransporterId$RabbitDriverToVehicle_Android_release() {
        return this.transporterId;
    }

    public int hashCode() {
        return this.transporterId.hashCode() + (this.messageTopicName.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("DriverToVehicleLinkContract(messageTopicName=", this.messageTopicName, ", transporterId=", this.transporterId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
