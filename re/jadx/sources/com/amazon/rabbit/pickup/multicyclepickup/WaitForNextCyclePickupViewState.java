package com.amazon.rabbit.pickup.multicyclepickup;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState;", "", "<init>", "()V", "Idle", "NetworkConnectivityChange", "UpdateEndWorkButtonVisibility", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState$Idle;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState$NetworkConnectivityChange;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState$UpdateEndWorkButtonVisibility;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WaitForNextCyclePickupViewState {

    /* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState$Idle;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends WaitForNextCyclePickupViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState$NetworkConnectivityChange;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState;", "networkAvailable", "", "<init>", "(Z)V", "getNetworkAvailable", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NetworkConnectivityChange extends WaitForNextCyclePickupViewState {
        private final boolean networkAvailable;

        public NetworkConnectivityChange(boolean z2) {
            super(null);
            this.networkAvailable = z2;
        }

        public static /* synthetic */ NetworkConnectivityChange copy$default(NetworkConnectivityChange networkConnectivityChange, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = networkConnectivityChange.networkAvailable;
            }
            return networkConnectivityChange.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getNetworkAvailable() {
            return this.networkAvailable;
        }

        public final NetworkConnectivityChange copy(boolean networkAvailable) {
            return new NetworkConnectivityChange(networkAvailable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NetworkConnectivityChange) && this.networkAvailable == ((NetworkConnectivityChange) other).networkAvailable;
        }

        public final boolean getNetworkAvailable() {
            return this.networkAvailable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.networkAvailable);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("NetworkConnectivityChange(networkAvailable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.networkAvailable);
        }
    }

    /* JADX INFO: compiled from: WaitForNextCyclePickupInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState$UpdateEndWorkButtonVisibility;", "Lcom/amazon/rabbit/pickup/multicyclepickup/WaitForNextCyclePickupViewState;", "shouldShow", "", "<init>", "(Z)V", "getShouldShow", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateEndWorkButtonVisibility extends WaitForNextCyclePickupViewState {
        private final boolean shouldShow;

        public UpdateEndWorkButtonVisibility(boolean z2) {
            super(null);
            this.shouldShow = z2;
        }

        public static /* synthetic */ UpdateEndWorkButtonVisibility copy$default(UpdateEndWorkButtonVisibility updateEndWorkButtonVisibility, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = updateEndWorkButtonVisibility.shouldShow;
            }
            return updateEndWorkButtonVisibility.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShouldShow() {
            return this.shouldShow;
        }

        public final UpdateEndWorkButtonVisibility copy(boolean shouldShow) {
            return new UpdateEndWorkButtonVisibility(shouldShow);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateEndWorkButtonVisibility) && this.shouldShow == ((UpdateEndWorkButtonVisibility) other).shouldShow;
        }

        public final boolean getShouldShow() {
            return this.shouldShow;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldShow);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("UpdateEndWorkButtonVisibility(shouldShow=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldShow);
        }
    }

    private WaitForNextCyclePickupViewState() {
    }

    public /* synthetic */ WaitForNextCyclePickupViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
