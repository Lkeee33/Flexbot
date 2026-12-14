package com.amazon.rabbit.pickup.multicyclepickup;

import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand;", "", "<init>", "()V", "OnTimeOut", "OnRouteAssigned", "OnEndWork", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand$OnEndWork;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand$OnRouteAssigned;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand$OnTimeOut;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WaitForNextCyclePickupCommand {

    /* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand$OnEndWork;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnEndWork extends WaitForNextCyclePickupCommand {
        public static final OnEndWork INSTANCE = new OnEndWork();

        private OnEndWork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand$OnRouteAssigned;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;)V", "getStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnRouteAssigned extends WaitForNextCyclePickupCommand {
        private final Stop stop;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnRouteAssigned(Stop stop) {
            super(null);
            Intrinsics.checkNotNullParameter(stop, "stop");
            this.stop = stop;
        }

        public static /* synthetic */ OnRouteAssigned copy$default(OnRouteAssigned onRouteAssigned, Stop stop, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stop = onRouteAssigned.stop;
            }
            return onRouteAssigned.copy(stop);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Stop getStop() {
            return this.stop;
        }

        public final OnRouteAssigned copy(Stop stop) {
            Intrinsics.checkNotNullParameter(stop, "stop");
            return new OnRouteAssigned(stop);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnRouteAssigned) && Intrinsics.areEqual(this.stop, ((OnRouteAssigned) other).stop);
        }

        public final Stop getStop() {
            return this.stop;
        }

        public int hashCode() {
            return this.stop.hashCode();
        }

        public String toString() {
            return "OnRouteAssigned(stop=" + this.stop + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand$OnTimeOut;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnTimeOut extends WaitForNextCyclePickupCommand {
        public static final OnTimeOut INSTANCE = new OnTimeOut();

        private OnTimeOut() {
            super(null);
        }
    }

    private WaitForNextCyclePickupCommand() {
    }

    public /* synthetic */ WaitForNextCyclePickupCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
