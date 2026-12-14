package com.amazon.rabbit.android.accesspoints.presentation.connecttoelocker;

import com.amazon.lastmile.itinerary.models.FulfillmentType;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerCheckInFailureReason;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerConnectionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToELockerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u0016\u0010\u0013\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÀ\u0003¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b\u0016J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResult;", "", "connectionStatus", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;", "fulfillmentType", "Lcom/amazon/lastmile/itinerary/models/FulfillmentType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentType;", "failureReason", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerCheckInFailureReason;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;Lcom/amazon/lastmile/itinerary/models/FulfillmentType;Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerCheckInFailureReason;)V", "getConnectionStatus$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;", "getFulfillmentType$RabbitAndroidAccessPoints_release", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentType;", "getFailureReason$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerCheckInFailureReason;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConnectToELockerResult {
    private final ELockerConnectionStatus connectionStatus;
    private final ELockerCheckInFailureReason failureReason;
    private final FulfillmentType fulfillmentType;

    public ConnectToELockerResult(ELockerConnectionStatus connectionStatus, FulfillmentType fulfillmentType, ELockerCheckInFailureReason eLockerCheckInFailureReason) {
        Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
        this.connectionStatus = connectionStatus;
        this.fulfillmentType = fulfillmentType;
        this.failureReason = eLockerCheckInFailureReason;
    }

    public /* synthetic */ ConnectToELockerResult(ELockerConnectionStatus eLockerConnectionStatus, FulfillmentType fulfillmentType, ELockerCheckInFailureReason eLockerCheckInFailureReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(eLockerConnectionStatus, (i2 & 2) != 0 ? null : fulfillmentType, (i2 & 4) != 0 ? null : eLockerCheckInFailureReason);
    }

    public static /* synthetic */ ConnectToELockerResult copy$default(ConnectToELockerResult connectToELockerResult, ELockerConnectionStatus eLockerConnectionStatus, FulfillmentType fulfillmentType, ELockerCheckInFailureReason eLockerCheckInFailureReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eLockerConnectionStatus = connectToELockerResult.connectionStatus;
        }
        if ((i2 & 2) != 0) {
            fulfillmentType = connectToELockerResult.fulfillmentType;
        }
        if ((i2 & 4) != 0) {
            eLockerCheckInFailureReason = connectToELockerResult.failureReason;
        }
        return connectToELockerResult.copy(eLockerConnectionStatus, fulfillmentType, eLockerCheckInFailureReason);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ELockerConnectionStatus getConnectionStatus() {
        return this.connectionStatus;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final FulfillmentType getFulfillmentType() {
        return this.fulfillmentType;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ELockerCheckInFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final ConnectToELockerResult copy(ELockerConnectionStatus connectionStatus, FulfillmentType fulfillmentType, ELockerCheckInFailureReason failureReason) {
        Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
        return new ConnectToELockerResult(connectionStatus, fulfillmentType, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectToELockerResult)) {
            return false;
        }
        ConnectToELockerResult connectToELockerResult = (ConnectToELockerResult) other;
        return this.connectionStatus == connectToELockerResult.connectionStatus && this.fulfillmentType == connectToELockerResult.fulfillmentType && this.failureReason == connectToELockerResult.failureReason;
    }

    public final ELockerConnectionStatus getConnectionStatus$RabbitAndroidAccessPoints_release() {
        return this.connectionStatus;
    }

    public final ELockerCheckInFailureReason getFailureReason$RabbitAndroidAccessPoints_release() {
        return this.failureReason;
    }

    public final FulfillmentType getFulfillmentType$RabbitAndroidAccessPoints_release() {
        return this.fulfillmentType;
    }

    public int hashCode() {
        int iHashCode = this.connectionStatus.hashCode() * 31;
        FulfillmentType fulfillmentType = this.fulfillmentType;
        int iHashCode2 = (iHashCode + (fulfillmentType == null ? 0 : fulfillmentType.hashCode())) * 31;
        ELockerCheckInFailureReason eLockerCheckInFailureReason = this.failureReason;
        return iHashCode2 + (eLockerCheckInFailureReason != null ? eLockerCheckInFailureReason.hashCode() : 0);
    }

    public String toString() {
        return "ConnectToELockerResult(connectionStatus=" + this.connectionStatus + ", fulfillmentType=" + this.fulfillmentType + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
