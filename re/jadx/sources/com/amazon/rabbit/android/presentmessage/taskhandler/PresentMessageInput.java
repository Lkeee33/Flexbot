package com.amazon.rabbit.android.presentmessage.taskhandler;

import com.amazon.rabbit.instruction.client.kotlin.CheckInSession;
import com.amazon.rabbit.instruction.client.kotlin.CheckInTravel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentMessageTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentmessage/taskhandler/PresentMessageInput;", "", "checkInTravel", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;", "CheckInSession", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession;", "reservationId", "", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession;Ljava/lang/String;)V", "getCheckInTravel", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;", "getCheckInSession", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession;", "getReservationId", "()Ljava/lang/String;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PresentMessageInput {
    private final CheckInSession CheckInSession;
    private final CheckInTravel checkInTravel;
    private final String reservationId;

    public PresentMessageInput(CheckInTravel checkInTravel, CheckInSession CheckInSession, String reservationId) {
        Intrinsics.checkNotNullParameter(checkInTravel, "checkInTravel");
        Intrinsics.checkNotNullParameter(CheckInSession, "CheckInSession");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        this.checkInTravel = checkInTravel;
        this.CheckInSession = CheckInSession;
        this.reservationId = reservationId;
    }

    public final CheckInSession getCheckInSession() {
        return this.CheckInSession;
    }

    public final CheckInTravel getCheckInTravel() {
        return this.checkInTravel;
    }

    public final String getReservationId() {
        return this.reservationId;
    }
}
