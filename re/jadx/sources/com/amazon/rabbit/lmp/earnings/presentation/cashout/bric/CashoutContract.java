package com.amazon.rabbit.lmp.earnings.presentation.cashout.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashoutContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/cashout/bric/CashoutContract;", "", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "setEarningsBiller", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CashoutContract {
    private ProviderEarningsBillerInternal earningsBiller;

    /* JADX WARN: Multi-variable type inference failed */
    public CashoutContract() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CashoutContract(ProviderEarningsBillerInternal providerEarningsBillerInternal) {
        this.earningsBiller = providerEarningsBillerInternal;
    }

    public /* synthetic */ CashoutContract(ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : providerEarningsBillerInternal);
    }

    public static /* synthetic */ CashoutContract copy$default(CashoutContract cashoutContract, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            providerEarningsBillerInternal = cashoutContract.earningsBiller;
        }
        return cashoutContract.copy(providerEarningsBillerInternal);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    public final CashoutContract copy(ProviderEarningsBillerInternal earningsBiller) {
        return new CashoutContract(earningsBiller);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CashoutContract) && Intrinsics.areEqual(this.earningsBiller, ((CashoutContract) other).earningsBiller);
    }

    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    public int hashCode() {
        ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
        if (providerEarningsBillerInternal == null) {
            return 0;
        }
        return providerEarningsBillerInternal.hashCode();
    }

    public final void setEarningsBiller(ProviderEarningsBillerInternal providerEarningsBillerInternal) {
        this.earningsBiller = providerEarningsBillerInternal;
    }

    public String toString() {
        return "CashoutContract(earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
