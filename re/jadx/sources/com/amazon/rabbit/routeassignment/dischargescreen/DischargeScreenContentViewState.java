package com.amazon.rabbit.routeassignment.dischargescreen;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DischargeScreenContentInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentViewState$Setup;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DischargeScreenContentViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DischargeScreenContentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentViewState$Setup;", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentViewState;", "payoutType", "Lcom/amazon/rabbit/routeassignment/dischargescreen/PayoutType;", "<init>", "(Lcom/amazon/rabbit/routeassignment/dischargescreen/PayoutType;)V", "getPayoutType", "()Lcom/amazon/rabbit/routeassignment/dischargescreen/PayoutType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends DischargeScreenContentViewState {
        public static final int $stable = 0;
        private final PayoutType payoutType;

        public Setup(PayoutType payoutType) {
            super(null);
            this.payoutType = payoutType;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, PayoutType payoutType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                payoutType = setup.payoutType;
            }
            return setup.copy(payoutType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PayoutType getPayoutType() {
            return this.payoutType;
        }

        public final Setup copy(PayoutType payoutType) {
            return new Setup(payoutType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && this.payoutType == ((Setup) other).payoutType;
        }

        public final PayoutType getPayoutType() {
            return this.payoutType;
        }

        public int hashCode() {
            PayoutType payoutType = this.payoutType;
            if (payoutType == null) {
                return 0;
            }
            return payoutType.hashCode();
        }

        public String toString() {
            return "Setup(payoutType=" + this.payoutType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private DischargeScreenContentViewState() {
    }

    public /* synthetic */ DischargeScreenContentViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
