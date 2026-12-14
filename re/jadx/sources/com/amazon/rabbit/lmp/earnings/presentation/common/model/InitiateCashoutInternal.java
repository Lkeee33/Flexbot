package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitiateCashoutInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/InitiateCashoutInternal;", "", "amount", "Lcom/amazon/rabbit/android/data/currency/Money;", "successMessage", "", "disclaimer", "errorTitle", "errorMessage", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getSuccessMessage", "()Ljava/lang/String;", "getDisclaimer", "getErrorTitle", "getErrorMessage", "isCashoutProcessFailed", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InitiateCashoutInternal {
    private final Money amount;
    private final String disclaimer;
    private final String errorMessage;
    private final String errorTitle;
    private final String successMessage;

    public InitiateCashoutInternal(Money money, String str, String str2, String str3, String str4) {
        this.amount = money;
        this.successMessage = str;
        this.disclaimer = str2;
        this.errorTitle = str3;
        this.errorMessage = str4;
    }

    public static /* synthetic */ InitiateCashoutInternal copy$default(InitiateCashoutInternal initiateCashoutInternal, Money money, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            money = initiateCashoutInternal.amount;
        }
        if ((i2 & 2) != 0) {
            str = initiateCashoutInternal.successMessage;
        }
        if ((i2 & 4) != 0) {
            str2 = initiateCashoutInternal.disclaimer;
        }
        if ((i2 & 8) != 0) {
            str3 = initiateCashoutInternal.errorTitle;
        }
        if ((i2 & 16) != 0) {
            str4 = initiateCashoutInternal.errorMessage;
        }
        String str5 = str4;
        String str6 = str2;
        return initiateCashoutInternal.copy(money, str, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Money getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final InitiateCashoutInternal copy(Money amount, String successMessage, String disclaimer, String errorTitle, String errorMessage) {
        return new InitiateCashoutInternal(amount, successMessage, disclaimer, errorTitle, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitiateCashoutInternal)) {
            return false;
        }
        InitiateCashoutInternal initiateCashoutInternal = (InitiateCashoutInternal) other;
        return Intrinsics.areEqual(this.amount, initiateCashoutInternal.amount) && Intrinsics.areEqual(this.successMessage, initiateCashoutInternal.successMessage) && Intrinsics.areEqual(this.disclaimer, initiateCashoutInternal.disclaimer) && Intrinsics.areEqual(this.errorTitle, initiateCashoutInternal.errorTitle) && Intrinsics.areEqual(this.errorMessage, initiateCashoutInternal.errorMessage);
    }

    public final Money getAmount() {
        return this.amount;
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

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public int hashCode() {
        Money money = this.amount;
        int iHashCode = (money == null ? 0 : money.hashCode()) * 31;
        String str = this.successMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.disclaimer;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorMessage;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isCashoutProcessFailed() {
        String str = this.errorTitle;
        if (str == null || str.length() == 0) {
            return false;
        }
        String str2 = this.successMessage;
        return str2 == null || str2.length() == 0;
    }

    public String toString() {
        Money money = this.amount;
        String str = this.successMessage;
        String str2 = this.disclaimer;
        String str3 = this.errorTitle;
        String str4 = this.errorMessage;
        StringBuilder sb = new StringBuilder("InitiateCashoutInternal(amount=");
        sb.append(money);
        sb.append(", successMessage=");
        sb.append(str);
        sb.append(", disclaimer=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", errorTitle=", str3, ", errorMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
