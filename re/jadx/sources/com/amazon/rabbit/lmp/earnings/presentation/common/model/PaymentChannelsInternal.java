package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentChannelsInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelsInternal;", "", "paymentMethods", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentMethodInternal;", "disclaimer", "", "errorTitle", "errorMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaymentMethods", "()Ljava/util/List;", "getDisclaimer", "()Ljava/lang/String;", "getErrorTitle", "getErrorMessage", "hasPaymentChannelFailure", "", "isPaymentChannelEmpty", "getFilteredPaymentMethodsForInstantRestricted", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaymentChannelsInternal {
    private final String disclaimer;
    private final String errorMessage;
    private final String errorTitle;
    private final List<PaymentMethodInternal> paymentMethods;

    public PaymentChannelsInternal(List<PaymentMethodInternal> paymentMethods, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(paymentMethods, "paymentMethods");
        this.paymentMethods = paymentMethods;
        this.disclaimer = str;
        this.errorTitle = str2;
        this.errorMessage = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentChannelsInternal copy$default(PaymentChannelsInternal paymentChannelsInternal, List list, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = paymentChannelsInternal.paymentMethods;
        }
        if ((i2 & 2) != 0) {
            str = paymentChannelsInternal.disclaimer;
        }
        if ((i2 & 4) != 0) {
            str2 = paymentChannelsInternal.errorTitle;
        }
        if ((i2 & 8) != 0) {
            str3 = paymentChannelsInternal.errorMessage;
        }
        return paymentChannelsInternal.copy(list, str, str2, str3);
    }

    public final List<PaymentMethodInternal> component1() {
        return this.paymentMethods;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final PaymentChannelsInternal copy(List<PaymentMethodInternal> paymentMethods, String disclaimer, String errorTitle, String errorMessage) {
        Intrinsics.checkNotNullParameter(paymentMethods, "paymentMethods");
        return new PaymentChannelsInternal(paymentMethods, disclaimer, errorTitle, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentChannelsInternal)) {
            return false;
        }
        PaymentChannelsInternal paymentChannelsInternal = (PaymentChannelsInternal) other;
        return Intrinsics.areEqual(this.paymentMethods, paymentChannelsInternal.paymentMethods) && Intrinsics.areEqual(this.disclaimer, paymentChannelsInternal.disclaimer) && Intrinsics.areEqual(this.errorTitle, paymentChannelsInternal.errorTitle) && Intrinsics.areEqual(this.errorMessage, paymentChannelsInternal.errorMessage);
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public final List<PaymentMethodInternal> getFilteredPaymentMethodsForInstantRestricted() {
        List<PaymentMethodInternal> list = this.paymentMethods;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PaymentMethodInternal paymentMethodInternal = (PaymentMethodInternal) obj;
            if (Intrinsics.areEqual(paymentMethodInternal.getPaymentSpeed(), PaymentSpeedInternal.INSTANT.INSTANCE) || Intrinsics.areEqual(paymentMethodInternal.getPaymentSpeed(), PaymentSpeedInternal.SAME_DAY.INSTANCE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<PaymentMethodInternal> getPaymentMethods() {
        return this.paymentMethods;
    }

    public final boolean hasPaymentChannelFailure() {
        String str = this.errorTitle;
        return !(str == null || str.length() == 0);
    }

    public int hashCode() {
        int iHashCode = this.paymentMethods.hashCode() * 31;
        String str = this.disclaimer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorMessage;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isPaymentChannelEmpty() {
        return this.paymentMethods.isEmpty();
    }

    public String toString() {
        List<PaymentMethodInternal> list = this.paymentMethods;
        String str = this.disclaimer;
        return C0742g$$ExternalSyntheticOutline0.m(DeviceSetting$Builder$$ExternalSyntheticOutline0.m("PaymentChannelsInternal(paymentMethods=", ", disclaimer=", str, ", errorTitle=", list), this.errorTitle, ", errorMessage=", this.errorMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
