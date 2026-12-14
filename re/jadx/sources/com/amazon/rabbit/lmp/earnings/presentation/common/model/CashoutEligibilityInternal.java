package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashoutEligibilityInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jg\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/CashoutEligibilityInternal;", "", "batchId", "", "balance", "Lcom/amazon/rabbit/android/data/currency/Money;", "holdCodeTitle", "holdCodeReason", AccountConstants.SUB_AUTHENTICATOR_ACCOUNT_TYPE_ATTRIBUTE, "accountNumberTail", "faqLink", "cashoutEligibilityStatus", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/currency/Money;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBatchId", "()Ljava/lang/String;", "getBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getHoldCodeTitle", "getHoldCodeReason", "getAccountType", "getAccountNumberTail", "getFaqLink", "getCashoutEligibilityStatus", "isEligible", "", "isInstantPayRestricted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CashoutEligibilityInternal {
    private final String accountNumberTail;
    private final String accountType;
    private final Money balance;
    private final String batchId;
    private final String cashoutEligibilityStatus;
    private final String faqLink;
    private final String holdCodeReason;
    private final String holdCodeTitle;

    public CashoutEligibilityInternal(String str, Money money, String str2, String str3, String str4, String str5, String str6, String cashoutEligibilityStatus) {
        Intrinsics.checkNotNullParameter(cashoutEligibilityStatus, "cashoutEligibilityStatus");
        this.batchId = str;
        this.balance = money;
        this.holdCodeTitle = str2;
        this.holdCodeReason = str3;
        this.accountType = str4;
        this.accountNumberTail = str5;
        this.faqLink = str6;
        this.cashoutEligibilityStatus = cashoutEligibilityStatus;
    }

    public static /* synthetic */ CashoutEligibilityInternal copy$default(CashoutEligibilityInternal cashoutEligibilityInternal, String str, Money money, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cashoutEligibilityInternal.batchId;
        }
        if ((i2 & 2) != 0) {
            money = cashoutEligibilityInternal.balance;
        }
        if ((i2 & 4) != 0) {
            str2 = cashoutEligibilityInternal.holdCodeTitle;
        }
        if ((i2 & 8) != 0) {
            str3 = cashoutEligibilityInternal.holdCodeReason;
        }
        if ((i2 & 16) != 0) {
            str4 = cashoutEligibilityInternal.accountType;
        }
        if ((i2 & 32) != 0) {
            str5 = cashoutEligibilityInternal.accountNumberTail;
        }
        if ((i2 & 64) != 0) {
            str6 = cashoutEligibilityInternal.faqLink;
        }
        if ((i2 & 128) != 0) {
            str7 = cashoutEligibilityInternal.cashoutEligibilityStatus;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return cashoutEligibilityInternal.copy(str, money, str2, str3, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBatchId() {
        return this.batchId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Money getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHoldCodeTitle() {
        return this.holdCodeTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHoldCodeReason() {
        return this.holdCodeReason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccountNumberTail() {
        return this.accountNumberTail;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFaqLink() {
        return this.faqLink;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCashoutEligibilityStatus() {
        return this.cashoutEligibilityStatus;
    }

    public final CashoutEligibilityInternal copy(String batchId, Money balance, String holdCodeTitle, String holdCodeReason, String accountType, String accountNumberTail, String faqLink, String cashoutEligibilityStatus) {
        Intrinsics.checkNotNullParameter(cashoutEligibilityStatus, "cashoutEligibilityStatus");
        return new CashoutEligibilityInternal(batchId, balance, holdCodeTitle, holdCodeReason, accountType, accountNumberTail, faqLink, cashoutEligibilityStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashoutEligibilityInternal)) {
            return false;
        }
        CashoutEligibilityInternal cashoutEligibilityInternal = (CashoutEligibilityInternal) other;
        return Intrinsics.areEqual(this.batchId, cashoutEligibilityInternal.batchId) && Intrinsics.areEqual(this.balance, cashoutEligibilityInternal.balance) && Intrinsics.areEqual(this.holdCodeTitle, cashoutEligibilityInternal.holdCodeTitle) && Intrinsics.areEqual(this.holdCodeReason, cashoutEligibilityInternal.holdCodeReason) && Intrinsics.areEqual(this.accountType, cashoutEligibilityInternal.accountType) && Intrinsics.areEqual(this.accountNumberTail, cashoutEligibilityInternal.accountNumberTail) && Intrinsics.areEqual(this.faqLink, cashoutEligibilityInternal.faqLink) && Intrinsics.areEqual(this.cashoutEligibilityStatus, cashoutEligibilityInternal.cashoutEligibilityStatus);
    }

    public final String getAccountNumberTail() {
        return this.accountNumberTail;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final Money getBalance() {
        return this.balance;
    }

    public final String getBatchId() {
        return this.batchId;
    }

    public final String getCashoutEligibilityStatus() {
        return this.cashoutEligibilityStatus;
    }

    public final String getFaqLink() {
        return this.faqLink;
    }

    public final String getHoldCodeReason() {
        return this.holdCodeReason;
    }

    public final String getHoldCodeTitle() {
        return this.holdCodeTitle;
    }

    public int hashCode() {
        String str = this.batchId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Money money = this.balance;
        int iHashCode2 = (iHashCode + (money == null ? 0 : money.hashCode())) * 31;
        String str2 = this.holdCodeTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.holdCodeReason;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accountType;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accountNumberTail;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.faqLink;
        return this.cashoutEligibilityStatus.hashCode() + ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final boolean isEligible() {
        return Intrinsics.areEqual(this.cashoutEligibilityStatus, EarningsConstants.ELIGIBLE) || Intrinsics.areEqual(this.cashoutEligibilityStatus, EarningsConstants.RESTRICTED_TO_INSTANT_CHANNEL);
    }

    public final boolean isInstantPayRestricted() {
        return Intrinsics.areEqual(this.cashoutEligibilityStatus, EarningsConstants.RESTRICTED_TO_INSTANT_CHANNEL);
    }

    public String toString() {
        String str = this.batchId;
        Money money = this.balance;
        String str2 = this.holdCodeTitle;
        String str3 = this.holdCodeReason;
        String str4 = this.accountType;
        String str5 = this.accountNumberTail;
        String str6 = this.faqLink;
        String str7 = this.cashoutEligibilityStatus;
        StringBuilder sb = new StringBuilder("CashoutEligibilityInternal(batchId=");
        sb.append(str);
        sb.append(", balance=");
        sb.append(money);
        sb.append(", holdCodeTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", holdCodeReason=", str3, ", accountType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", accountNumberTail=", str5, ", faqLink=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str6, ", cashoutEligibilityStatus=", str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
