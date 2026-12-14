package com.amazon.rabbit.android.onroad.startsearchingforbeacons.taskhandler.checkin;

import com.amazon.rabbit.instruction.client.kotlin.CheckInBluetoothBeacons;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartSearchingForBeaconsTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/startsearchingforbeacons/taskhandler/checkin/StartSearchingForBeaconsInput;", "", "reservationId", "", "checkInBluetoothBeacons", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons;)V", "getReservationId", "()Ljava/lang/String;", "getCheckInBluetoothBeacons", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StartSearchingForBeaconsInput {
    private final CheckInBluetoothBeacons checkInBluetoothBeacons;
    private final String reservationId;

    public StartSearchingForBeaconsInput(String reservationId, CheckInBluetoothBeacons checkInBluetoothBeacons) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(checkInBluetoothBeacons, "checkInBluetoothBeacons");
        this.reservationId = reservationId;
        this.checkInBluetoothBeacons = checkInBluetoothBeacons;
    }

    public final CheckInBluetoothBeacons getCheckInBluetoothBeacons() {
        return this.checkInBluetoothBeacons;
    }

    public final String getReservationId() {
        return this.reservationId;
    }
}
