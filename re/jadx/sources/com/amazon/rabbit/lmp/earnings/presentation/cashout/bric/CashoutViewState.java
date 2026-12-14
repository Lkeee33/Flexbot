package com.amazon.rabbit.lmp.earnings.presentation.cashout.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashoutInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/cashout/bric/CashoutViewState;", "", "cashoutData", "Lcom/amazon/rabbit/lmp/earnings/presentation/cashout/bric/CashoutData;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/cashout/bric/CashoutData;)V", "getCashoutData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/cashout/bric/CashoutData;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CashoutViewState {
    private final CashoutData cashoutData;

    public CashoutViewState(CashoutData cashoutData) {
        Intrinsics.checkNotNullParameter(cashoutData, "cashoutData");
        this.cashoutData = cashoutData;
    }

    public static /* synthetic */ CashoutViewState copy$default(CashoutViewState cashoutViewState, CashoutData cashoutData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cashoutData = cashoutViewState.cashoutData;
        }
        return cashoutViewState.copy(cashoutData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CashoutData getCashoutData() {
        return this.cashoutData;
    }

    public final CashoutViewState copy(CashoutData cashoutData) {
        Intrinsics.checkNotNullParameter(cashoutData, "cashoutData");
        return new CashoutViewState(cashoutData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CashoutViewState) && Intrinsics.areEqual(this.cashoutData, ((CashoutViewState) other).cashoutData);
    }

    public final CashoutData getCashoutData() {
        return this.cashoutData;
    }

    public int hashCode() {
        return this.cashoutData.hashCode();
    }

    public String toString() {
        return "CashoutViewState(cashoutData=" + this.cashoutData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
