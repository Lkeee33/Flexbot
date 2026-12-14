package com.amazon.rabbit.routeassignment.dischargescreen;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DischargeScreenContentContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentContract;", "", "payoutType", "Lcom/amazon/rabbit/routeassignment/dischargescreen/PayoutType;", "<init>", "(Lcom/amazon/rabbit/routeassignment/dischargescreen/PayoutType;)V", "getPayoutType", "()Lcom/amazon/rabbit/routeassignment/dischargescreen/PayoutType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DischargeScreenContentContract {
    public static final int $stable = 0;
    private final PayoutType payoutType;

    /* JADX WARN: Multi-variable type inference failed */
    public DischargeScreenContentContract() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DischargeScreenContentContract(PayoutType payoutType) {
        this.payoutType = payoutType;
    }

    public /* synthetic */ DischargeScreenContentContract(PayoutType payoutType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : payoutType);
    }

    public static /* synthetic */ DischargeScreenContentContract copy$default(DischargeScreenContentContract dischargeScreenContentContract, PayoutType payoutType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            payoutType = dischargeScreenContentContract.payoutType;
        }
        return dischargeScreenContentContract.copy(payoutType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PayoutType getPayoutType() {
        return this.payoutType;
    }

    public final DischargeScreenContentContract copy(PayoutType payoutType) {
        return new DischargeScreenContentContract(payoutType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DischargeScreenContentContract) && this.payoutType == ((DischargeScreenContentContract) other).payoutType;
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
        return "DischargeScreenContentContract(payoutType=" + this.payoutType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
