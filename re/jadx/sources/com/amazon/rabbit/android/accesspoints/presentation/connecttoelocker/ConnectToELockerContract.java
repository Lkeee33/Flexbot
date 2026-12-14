package com.amazon.rabbit.android.accesspoints.presentation.connecttoelocker;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToELockerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0017J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerContract;", "", "connectingResources", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResources;", "connectedResources", "troubleshootResources", "checkInModel", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/CheckInModel;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResources;Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResources;Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResources;Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/CheckInModel;)V", "getConnectingResources$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResources;", "getConnectedResources$RabbitAndroidAccessPoints_release", "getTroubleshootResources$RabbitAndroidAccessPoints_release", "getCheckInModel$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/CheckInModel;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConnectToELockerContract {
    private final CheckInModel checkInModel;
    private final ConnectToELockerResources connectedResources;
    private final ConnectToELockerResources connectingResources;
    private final ConnectToELockerResources troubleshootResources;

    public ConnectToELockerContract(ConnectToELockerResources connectingResources, ConnectToELockerResources connectedResources, ConnectToELockerResources troubleshootResources, CheckInModel checkInModel) {
        Intrinsics.checkNotNullParameter(connectingResources, "connectingResources");
        Intrinsics.checkNotNullParameter(connectedResources, "connectedResources");
        Intrinsics.checkNotNullParameter(troubleshootResources, "troubleshootResources");
        Intrinsics.checkNotNullParameter(checkInModel, "checkInModel");
        this.connectingResources = connectingResources;
        this.connectedResources = connectedResources;
        this.troubleshootResources = troubleshootResources;
        this.checkInModel = checkInModel;
    }

    public static /* synthetic */ ConnectToELockerContract copy$default(ConnectToELockerContract connectToELockerContract, ConnectToELockerResources connectToELockerResources, ConnectToELockerResources connectToELockerResources2, ConnectToELockerResources connectToELockerResources3, CheckInModel checkInModel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            connectToELockerResources = connectToELockerContract.connectingResources;
        }
        if ((i2 & 2) != 0) {
            connectToELockerResources2 = connectToELockerContract.connectedResources;
        }
        if ((i2 & 4) != 0) {
            connectToELockerResources3 = connectToELockerContract.troubleshootResources;
        }
        if ((i2 & 8) != 0) {
            checkInModel = connectToELockerContract.checkInModel;
        }
        return connectToELockerContract.copy(connectToELockerResources, connectToELockerResources2, connectToELockerResources3, checkInModel);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ConnectToELockerResources getConnectingResources() {
        return this.connectingResources;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ConnectToELockerResources getConnectedResources() {
        return this.connectedResources;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ConnectToELockerResources getTroubleshootResources() {
        return this.troubleshootResources;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final CheckInModel getCheckInModel() {
        return this.checkInModel;
    }

    public final ConnectToELockerContract copy(ConnectToELockerResources connectingResources, ConnectToELockerResources connectedResources, ConnectToELockerResources troubleshootResources, CheckInModel checkInModel) {
        Intrinsics.checkNotNullParameter(connectingResources, "connectingResources");
        Intrinsics.checkNotNullParameter(connectedResources, "connectedResources");
        Intrinsics.checkNotNullParameter(troubleshootResources, "troubleshootResources");
        Intrinsics.checkNotNullParameter(checkInModel, "checkInModel");
        return new ConnectToELockerContract(connectingResources, connectedResources, troubleshootResources, checkInModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectToELockerContract)) {
            return false;
        }
        ConnectToELockerContract connectToELockerContract = (ConnectToELockerContract) other;
        return Intrinsics.areEqual(this.connectingResources, connectToELockerContract.connectingResources) && Intrinsics.areEqual(this.connectedResources, connectToELockerContract.connectedResources) && Intrinsics.areEqual(this.troubleshootResources, connectToELockerContract.troubleshootResources) && Intrinsics.areEqual(this.checkInModel, connectToELockerContract.checkInModel);
    }

    public final CheckInModel getCheckInModel$RabbitAndroidAccessPoints_release() {
        return this.checkInModel;
    }

    public final ConnectToELockerResources getConnectedResources$RabbitAndroidAccessPoints_release() {
        return this.connectedResources;
    }

    public final ConnectToELockerResources getConnectingResources$RabbitAndroidAccessPoints_release() {
        return this.connectingResources;
    }

    public final ConnectToELockerResources getTroubleshootResources$RabbitAndroidAccessPoints_release() {
        return this.troubleshootResources;
    }

    public int hashCode() {
        return this.checkInModel.hashCode() + ((this.troubleshootResources.hashCode() + ((this.connectedResources.hashCode() + (this.connectingResources.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ConnectToELockerContract(connectingResources=" + this.connectingResources + ", connectedResources=" + this.connectedResources + ", troubleshootResources=" + this.troubleshootResources + ", checkInModel=" + this.checkInModel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
