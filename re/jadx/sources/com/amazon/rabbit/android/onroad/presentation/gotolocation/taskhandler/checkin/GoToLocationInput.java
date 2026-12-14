package com.amazon.rabbit.android.onroad.presentation.gotolocation.taskhandler.checkin;

import com.amazon.rabbit.instruction.client.kotlin.CheckInTravel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GoToLocationTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/gotolocation/taskhandler/checkin/GoToLocationInput;", "", "reservationId", "", "transportationMode", "checkInTravel", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;", "pickupInstructions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;Ljava/lang/String;)V", "getReservationId", "()Ljava/lang/String;", "getTransportationMode", "getCheckInTravel", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;", "getPickupInstructions", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GoToLocationInput {
    private final CheckInTravel checkInTravel;
    private final String pickupInstructions;
    private final String reservationId;
    private final String transportationMode;

    public GoToLocationInput(String reservationId, String transportationMode, CheckInTravel checkInTravel, String str) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(transportationMode, "transportationMode");
        Intrinsics.checkNotNullParameter(checkInTravel, "checkInTravel");
        this.reservationId = reservationId;
        this.transportationMode = transportationMode;
        this.checkInTravel = checkInTravel;
        this.pickupInstructions = str;
    }

    public final CheckInTravel getCheckInTravel() {
        return this.checkInTravel;
    }

    public final String getPickupInstructions() {
        return this.pickupInstructions;
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public final String getTransportationMode() {
        return this.transportationMode;
    }
}
