package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentChannelsInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentMethodInternal;", "", "channelName", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;", "channelDescription", "", "transactionFee", "Lcom/amazon/rabbit/android/data/currency/Money;", "paymentSpeed", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentSpeedInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;Ljava/lang/String;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentSpeedInternal;)V", "getChannelName", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;", "getChannelDescription", "()Ljava/lang/String;", "getTransactionFee", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getPaymentSpeed", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentSpeedInternal;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaymentMethodInternal {
    private final String channelDescription;
    private final PaymentChannelNameInternal channelName;
    private final PaymentSpeedInternal paymentSpeed;
    private final Money transactionFee;

    public PaymentMethodInternal(PaymentChannelNameInternal paymentChannelNameInternal, String str, Money money, PaymentSpeedInternal paymentSpeedInternal) {
        this.channelName = paymentChannelNameInternal;
        this.channelDescription = str;
        this.transactionFee = money;
        this.paymentSpeed = paymentSpeedInternal;
    }

    public static /* synthetic */ PaymentMethodInternal copy$default(PaymentMethodInternal paymentMethodInternal, PaymentChannelNameInternal paymentChannelNameInternal, String str, Money money, PaymentSpeedInternal paymentSpeedInternal, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            paymentChannelNameInternal = paymentMethodInternal.channelName;
        }
        if ((i2 & 2) != 0) {
            str = paymentMethodInternal.channelDescription;
        }
        if ((i2 & 4) != 0) {
            money = paymentMethodInternal.transactionFee;
        }
        if ((i2 & 8) != 0) {
            paymentSpeedInternal = paymentMethodInternal.paymentSpeed;
        }
        return paymentMethodInternal.copy(paymentChannelNameInternal, str, money, paymentSpeedInternal);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentChannelNameInternal getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannelDescription() {
        return this.channelDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Money getTransactionFee() {
        return this.transactionFee;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PaymentSpeedInternal getPaymentSpeed() {
        return this.paymentSpeed;
    }

    public final PaymentMethodInternal copy(PaymentChannelNameInternal channelName, String channelDescription, Money transactionFee, PaymentSpeedInternal paymentSpeed) {
        return new PaymentMethodInternal(channelName, channelDescription, transactionFee, paymentSpeed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodInternal)) {
            return false;
        }
        PaymentMethodInternal paymentMethodInternal = (PaymentMethodInternal) other;
        return Intrinsics.areEqual(this.channelName, paymentMethodInternal.channelName) && Intrinsics.areEqual(this.channelDescription, paymentMethodInternal.channelDescription) && Intrinsics.areEqual(this.transactionFee, paymentMethodInternal.transactionFee) && Intrinsics.areEqual(this.paymentSpeed, paymentMethodInternal.paymentSpeed);
    }

    public final String getChannelDescription() {
        return this.channelDescription;
    }

    public final PaymentChannelNameInternal getChannelName() {
        return this.channelName;
    }

    public final PaymentSpeedInternal getPaymentSpeed() {
        return this.paymentSpeed;
    }

    public final Money getTransactionFee() {
        return this.transactionFee;
    }

    public int hashCode() {
        PaymentChannelNameInternal paymentChannelNameInternal = this.channelName;
        int iHashCode = (paymentChannelNameInternal == null ? 0 : paymentChannelNameInternal.hashCode()) * 31;
        String str = this.channelDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Money money = this.transactionFee;
        int iHashCode3 = (iHashCode2 + (money == null ? 0 : money.hashCode())) * 31;
        PaymentSpeedInternal paymentSpeedInternal = this.paymentSpeed;
        return iHashCode3 + (paymentSpeedInternal != null ? paymentSpeedInternal.hashCode() : 0);
    }

    public String toString() {
        return "PaymentMethodInternal(channelName=" + this.channelName + ", channelDescription=" + this.channelDescription + ", transactionFee=" + this.transactionFee + ", paymentSpeed=" + this.paymentSpeed + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
