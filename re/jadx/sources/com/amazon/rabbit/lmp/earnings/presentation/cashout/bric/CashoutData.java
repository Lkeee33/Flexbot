package com.amazon.rabbit.lmp.earnings.presentation.cashout.bric;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.CashoutEligibilityInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.InitiateCashoutInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.PaymentChannelsInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashoutInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010'\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003JO\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0014\u00100\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u000203HÖ\u0081\u0004J\n\u00104\u001a\u000205HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00066"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/cashout/bric/CashoutData;", "", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "cause", "", "isLoading", "", "cashoutEligibility", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/CashoutEligibilityInternal;", "paymentChannels", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelsInternal;", "initiateCashout", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/InitiateCashoutInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;Ljava/lang/Throwable;ZLcom/amazon/rabbit/lmp/earnings/presentation/common/model/CashoutEligibilityInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/InitiateCashoutInternal;)V", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "setEarningsBiller", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getCause", "()Ljava/lang/Throwable;", "setCause", "(Ljava/lang/Throwable;)V", "()Z", "setLoading", "(Z)V", "getCashoutEligibility", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/CashoutEligibilityInternal;", "setCashoutEligibility", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/CashoutEligibilityInternal;)V", "getPaymentChannels", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelsInternal;", "setPaymentChannels", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelsInternal;)V", "getInitiateCashout", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/InitiateCashoutInternal;", "setInitiateCashout", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/InitiateCashoutInternal;)V", "updateLoadingAndCause", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CashoutData {
    private CashoutEligibilityInternal cashoutEligibility;
    private Throwable cause;
    private ProviderEarningsBillerInternal earningsBiller;
    private InitiateCashoutInternal initiateCashout;
    private boolean isLoading;
    private PaymentChannelsInternal paymentChannels;

    public CashoutData() {
        this(null, null, false, null, null, null, 63, null);
    }

    public CashoutData(ProviderEarningsBillerInternal providerEarningsBillerInternal, Throwable th, boolean z2, CashoutEligibilityInternal cashoutEligibilityInternal, PaymentChannelsInternal paymentChannelsInternal, InitiateCashoutInternal initiateCashoutInternal) {
        this.earningsBiller = providerEarningsBillerInternal;
        this.cause = th;
        this.isLoading = z2;
        this.cashoutEligibility = cashoutEligibilityInternal;
        this.paymentChannels = paymentChannelsInternal;
        this.initiateCashout = initiateCashoutInternal;
    }

    public /* synthetic */ CashoutData(ProviderEarningsBillerInternal providerEarningsBillerInternal, Throwable th, boolean z2, CashoutEligibilityInternal cashoutEligibilityInternal, PaymentChannelsInternal paymentChannelsInternal, InitiateCashoutInternal initiateCashoutInternal, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : providerEarningsBillerInternal, (i2 & 2) != 0 ? null : th, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? null : cashoutEligibilityInternal, (i2 & 16) != 0 ? null : paymentChannelsInternal, (i2 & 32) != 0 ? null : initiateCashoutInternal);
    }

    public static /* synthetic */ CashoutData copy$default(CashoutData cashoutData, ProviderEarningsBillerInternal providerEarningsBillerInternal, Throwable th, boolean z2, CashoutEligibilityInternal cashoutEligibilityInternal, PaymentChannelsInternal paymentChannelsInternal, InitiateCashoutInternal initiateCashoutInternal, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            providerEarningsBillerInternal = cashoutData.earningsBiller;
        }
        if ((i2 & 2) != 0) {
            th = cashoutData.cause;
        }
        if ((i2 & 4) != 0) {
            z2 = cashoutData.isLoading;
        }
        if ((i2 & 8) != 0) {
            cashoutEligibilityInternal = cashoutData.cashoutEligibility;
        }
        if ((i2 & 16) != 0) {
            paymentChannelsInternal = cashoutData.paymentChannels;
        }
        if ((i2 & 32) != 0) {
            initiateCashoutInternal = cashoutData.initiateCashout;
        }
        PaymentChannelsInternal paymentChannelsInternal2 = paymentChannelsInternal;
        InitiateCashoutInternal initiateCashoutInternal2 = initiateCashoutInternal;
        return cashoutData.copy(providerEarningsBillerInternal, th, z2, cashoutEligibilityInternal, paymentChannelsInternal2, initiateCashoutInternal2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CashoutEligibilityInternal getCashoutEligibility() {
        return this.cashoutEligibility;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaymentChannelsInternal getPaymentChannels() {
        return this.paymentChannels;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InitiateCashoutInternal getInitiateCashout() {
        return this.initiateCashout;
    }

    public final CashoutData copy(ProviderEarningsBillerInternal earningsBiller, Throwable cause, boolean isLoading, CashoutEligibilityInternal cashoutEligibility, PaymentChannelsInternal paymentChannels, InitiateCashoutInternal initiateCashout) {
        return new CashoutData(earningsBiller, cause, isLoading, cashoutEligibility, paymentChannels, initiateCashout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashoutData)) {
            return false;
        }
        CashoutData cashoutData = (CashoutData) other;
        return Intrinsics.areEqual(this.earningsBiller, cashoutData.earningsBiller) && Intrinsics.areEqual(this.cause, cashoutData.cause) && this.isLoading == cashoutData.isLoading && Intrinsics.areEqual(this.cashoutEligibility, cashoutData.cashoutEligibility) && Intrinsics.areEqual(this.paymentChannels, cashoutData.paymentChannels) && Intrinsics.areEqual(this.initiateCashout, cashoutData.initiateCashout);
    }

    public final CashoutEligibilityInternal getCashoutEligibility() {
        return this.cashoutEligibility;
    }

    public final Throwable getCause() {
        return this.cause;
    }

    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    public final InitiateCashoutInternal getInitiateCashout() {
        return this.initiateCashout;
    }

    public final PaymentChannelsInternal getPaymentChannels() {
        return this.paymentChannels;
    }

    public int hashCode() {
        ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
        int iHashCode = (providerEarningsBillerInternal == null ? 0 : providerEarningsBillerInternal.hashCode()) * 31;
        Throwable th = this.cause;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode + (th == null ? 0 : th.hashCode())) * 31, 31, this.isLoading);
        CashoutEligibilityInternal cashoutEligibilityInternal = this.cashoutEligibility;
        int iHashCode2 = (iM + (cashoutEligibilityInternal == null ? 0 : cashoutEligibilityInternal.hashCode())) * 31;
        PaymentChannelsInternal paymentChannelsInternal = this.paymentChannels;
        int iHashCode3 = (iHashCode2 + (paymentChannelsInternal == null ? 0 : paymentChannelsInternal.hashCode())) * 31;
        InitiateCashoutInternal initiateCashoutInternal = this.initiateCashout;
        return iHashCode3 + (initiateCashoutInternal != null ? initiateCashoutInternal.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final void setCashoutEligibility(CashoutEligibilityInternal cashoutEligibilityInternal) {
        this.cashoutEligibility = cashoutEligibilityInternal;
    }

    public final void setCause(Throwable th) {
        this.cause = th;
    }

    public final void setEarningsBiller(ProviderEarningsBillerInternal providerEarningsBillerInternal) {
        this.earningsBiller = providerEarningsBillerInternal;
    }

    public final void setInitiateCashout(InitiateCashoutInternal initiateCashoutInternal) {
        this.initiateCashout = initiateCashoutInternal;
    }

    public final void setLoading(boolean z2) {
        this.isLoading = z2;
    }

    public final void setPaymentChannels(PaymentChannelsInternal paymentChannelsInternal) {
        this.paymentChannels = paymentChannelsInternal;
    }

    public String toString() {
        return "CashoutData(earningsBiller=" + this.earningsBiller + ", cause=" + this.cause + ", isLoading=" + this.isLoading + ", cashoutEligibility=" + this.cashoutEligibility + ", paymentChannels=" + this.paymentChannels + ", initiateCashout=" + this.initiateCashout + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    public final void updateLoadingAndCause(boolean isLoading, Throwable cause) {
        this.isLoading = isLoading;
        this.cause = cause;
    }
}
